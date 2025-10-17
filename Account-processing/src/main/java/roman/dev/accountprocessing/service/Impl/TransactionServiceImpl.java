package roman.dev.accountprocessing.service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import roman.dev.accountprocessing.DTO.transaction.TransactionMessageDTO;
import roman.dev.accountprocessing.Entity.AccountEntity;
import roman.dev.accountprocessing.Entity.PaymentEntity;
import roman.dev.accountprocessing.Entity.TransactionEntity;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;
import roman.dev.accountprocessing.Entity.enums.PaymentType;
import roman.dev.accountprocessing.Entity.enums.TransactionStatus;
import roman.dev.accountprocessing.exception.AccountNotFoundException;
import roman.dev.accountprocessing.mapper.TransactionMapper;
import roman.dev.accountprocessing.repository.AccountRepository;
import roman.dev.accountprocessing.repository.PaymentRepository;
import roman.dev.accountprocessing.repository.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionServiceImpl {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final PaymentRepository paymentRepository;
    private final TransactionMapper transactionMapper;

    @Value("${transaction.limit.count:10}")
    private int transactionLimitCount;

    @Value("${transaction.limit.period.hours:24}")
    private long transactionLimitPeriodHours;

    @Transactional
    public void transactionProcess(TransactionMessageDTO messageDTO) {
        if (!accountRepository.existsById(messageDTO.getAccountId())) {
            log.warn("Account with ID {} not found", messageDTO.getAccountId());
            throw new AccountNotFoundException("Account with ID " + messageDTO.getAccountId() + " not found");
        }

        TransactionEntity transactionEntity = transactionMapper.toEntity(messageDTO);
        transactionEntity.setStatus(TransactionStatus.PROCESSING);
        transactionEntity.setTimestamp(LocalDateTime.now());
        transactionRepository.save(transactionEntity);

        AccountEntity account = accountRepository.getReferenceById(messageDTO.getAccountId());

        if (account.getStatus().equals(AccountStatus.BLOCKED)
                || account.getStatus().equals(AccountStatus.CLOSED)
                || account.getStatus().equals(AccountStatus.PENDING)
                || account.getStatus().equals(AccountStatus.FROZEN)
        ) {
            transactionEntity.setStatus(TransactionStatus.BLOCKED);
            transactionRepository.save(transactionEntity);
            log.info("Transaction for account {} rejected: account status: {}", messageDTO.getAccountId(), account.getStatus());
            return;
        }

        if (messageDTO.getCardId() != null && checkTransactionLimit(String.valueOf(messageDTO.getCardId()))) {
            account.setStatus(AccountStatus.BLOCKED);
            accountRepository.save(account);
            transactionEntity.setStatus(TransactionStatus.BLOCKED);
            transactionRepository.save(transactionEntity);
            log.info("Account {} is blocked: transaction limit exceeded for cardId {}",
                    messageDTO.getAccountId(), messageDTO.getCardId());
            return;
        }

        BigDecimal transactionAmount = messageDTO.getAmount();
        if (messageDTO.getIsCredit()) {
            account.setBalance(account.getBalance().add(transactionAmount));
            transactionEntity.setStatus(TransactionStatus.COMPLETE);
            log.info("Accrual of {} to account {}", transactionAmount, messageDTO.getAccountId());
        } else {
            if (account.getBalance().compareTo(transactionAmount) >= 0) {
                account.setBalance(account.getBalance().subtract(transactionAmount));
                transactionEntity.setStatus(TransactionStatus.COMPLETE);
                log.info("Debit of {} from account {}", transactionAmount, messageDTO.getAccountId());
            } else {
                transactionEntity.setStatus(TransactionStatus.CANCELLED);
                transactionRepository.save(transactionEntity);
                log.info("Transaction for account {} rejected: insufficient funds", messageDTO.getAccountId());
                return;
            }
        }
        accountRepository.save(account);
        transactionRepository.save(transactionEntity);

        if (account.getIsRecalc()) {
            if (messageDTO.getIsCredit()) {
                processCreditPayment(account, transactionEntity.getTimestamp());
            } else {
                createPaymentSchedule(account, transactionAmount);
            }
        }
    }

    private boolean checkTransactionLimit(String cardId) {
        LocalDateTime startTime = LocalDateTime.now().minus(transactionLimitPeriodHours, ChronoUnit.HOURS);
        long transactionCount = transactionRepository.countByCardIdAndTimestampAfter(cardId, startTime);
        return transactionCount > transactionLimitCount;
    }

    private void createPaymentSchedule(AccountEntity account, BigDecimal amount) {

        if (paymentRepository.existsByAccountId(account.getId())) {
            return;
        }

        int monthCount = 60;
        BigDecimal monthlyRate = account.getInterestRate().divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);
        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate);
        BigDecimal ratePowerN = onePlusRate.pow(monthCount);
        BigDecimal annuityPayment = amount.multiply(
                monthlyRate.multiply(ratePowerN)
                        .divide(ratePowerN.subtract(BigDecimal.ONE), 10, RoundingMode.HALF_UP)
        );

        BigDecimal remainingDebt = amount;
        LocalDateTime paymentDate = LocalDateTime.now().plusMonths(1);

        for (int i = 0; i < monthCount; i++) {
            BigDecimal interestAmount = remainingDebt.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
            BigDecimal debtAmount = annuityPayment.subtract(interestAmount).setScale(2, RoundingMode.HALF_UP);
            remainingDebt = remainingDebt.subtract(debtAmount).setScale(2, RoundingMode.HALF_UP);

            PaymentEntity payment = new PaymentEntity();
            payment.setAccountId(account.getId());
            payment.setPaymentDate(paymentDate);
            payment.setAmount(annuityPayment);
            payment.setIsCredit(false);
            payment.setPayedAt(null);
            payment.setType(PaymentType.valueOf("ANNUITY"));
            payment.setExpired(false);
            paymentRepository.save(payment);

            paymentDate = paymentDate.plusMonths(1);
        }
    }

    private void processCreditPayment(AccountEntity account, LocalDateTime transactionTime) {
        List<PaymentEntity> duePayments = paymentRepository.findByAccountIdAndPaymentDateBeforeAndPayedAtIsNull(
                account.getId(), transactionTime);

        for (PaymentEntity payment : duePayments) {
            if (account.getBalance().compareTo(payment.getAmount()) >= 0) {

                account.setBalance(account.getBalance().subtract(payment.getAmount()));
                payment.setPayedAt(transactionTime);
                log.info("Payment {} for account {} completed", payment.getId(), account.getId());
            } else {
                payment.setExpired(true);
                log.info("Payment {} for account {} overdue: insufficient funds", payment.getId(), account.getId());
            }
            paymentRepository.save(payment);
        }
        accountRepository.save(account);
    }
}
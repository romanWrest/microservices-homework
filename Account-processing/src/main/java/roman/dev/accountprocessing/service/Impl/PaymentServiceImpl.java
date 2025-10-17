package roman.dev.accountprocessing.service.Impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import roman.dev.accountprocessing.DTO.payment.PaymentMessageDTO;
import roman.dev.accountprocessing.Entity.AccountEntity;
import roman.dev.accountprocessing.Entity.PaymentEntity;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;
import roman.dev.accountprocessing.exception.AccountNotFoundException;
import roman.dev.accountprocessing.repository.AccountRepository;
import roman.dev.accountprocessing.repository.PaymentRepository;
import roman.dev.accountprocessing.service.PaymentService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final AccountRepository accountRepository;
    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(AccountRepository accountRepository, PaymentRepository paymentRepository) {
        this.accountRepository = accountRepository;
        this.paymentRepository = paymentRepository;
    }

    @KafkaListener(topics = "client_payments", groupId = "account-processing-group")
    @Transactional
    @Override
    public void paymentProcess(PaymentMessageDTO paymentMessageDTO) {
        AccountEntity account = accountRepository.findById(paymentMessageDTO.getAccountId())
                .orElseThrow(() -> {
                    log.error("Account with ID {} not found", paymentMessageDTO.getAccountId());
                    return new AccountNotFoundException("Аккаунт с ID " + paymentMessageDTO.getAccountId() + " не найден");
                });

        if (!account.getIsRecalc()) {
            log.info("Account {} is not a credit account, payment rejected", paymentMessageDTO.getAccountId());
            return;
        }

        if (account.getStatus().equals(AccountStatus.BLOCKED)
                || account.getStatus().equals(AccountStatus.CLOSED)
                || account.getStatus().equals(AccountStatus.PENDING)
                || account.getStatus().equals(AccountStatus.FROZEN)
        ) {
            log.info("Payment for account {} rejected: account is blocked or seized", paymentMessageDTO.getAccountId());
            return;
        }

        List<PaymentEntity> duePayments = paymentRepository
                .findByAccountIdAndPayedAtIsNullAndExpiredFalse(paymentMessageDTO.getAccountId());
        BigDecimal totalDebt = duePayments.stream()
                .map(PaymentEntity::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (paymentMessageDTO.getAmount().compareTo(totalDebt) != 0) {
            log.info("Payment amount {} does not match debt {} for account {}",
                    paymentMessageDTO.getAmount(), totalDebt, paymentMessageDTO.getAccountId());
            return;
        }

        if (account.getBalance().compareTo(paymentMessageDTO.getAmount()) < 0) {
            log.info("Insufficient funds in account {} for payment {}",
                    paymentMessageDTO.getAccountId(), paymentMessageDTO.getAmount());
            return;
        }
        account.setBalance(account.getBalance().subtract(paymentMessageDTO.getAmount()));
        accountRepository.save(account);

        PaymentEntity newPayment = new PaymentEntity();
        newPayment.setAccountId(paymentMessageDTO.getAccountId());
        newPayment.setPaymentDate(LocalDateTime.now());
        newPayment.setAmount(paymentMessageDTO.getAmount());
        newPayment.setIsCredit(true);
        newPayment.setPayedAt(LocalDateTime.now());
        newPayment.setType(paymentMessageDTO.getType());
        newPayment.setExpired(false);
        paymentRepository.save(newPayment);

        for (PaymentEntity payment : duePayments) {
            payment.setPayedAt(LocalDateTime.now());
            payment.setExpired(false);
            paymentRepository.save(payment);
        }

        log.info("Payment of amount {} for account {} successfully processed",
                paymentMessageDTO.getAmount(), paymentMessageDTO.getAccountId());
    }
}
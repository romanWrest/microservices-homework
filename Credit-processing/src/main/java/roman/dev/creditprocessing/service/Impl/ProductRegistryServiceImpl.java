package roman.dev.creditprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import roman.dev.creditprocessing.DTO.ClientInfo.ClientInfoDTO;
import roman.dev.creditprocessing.DTO.clientProduct.ClientProductMessageDTO;
import roman.dev.creditprocessing.Entity.PaymentRegistryEntity;
import roman.dev.creditprocessing.Entity.ProductRegistryEntity;
import roman.dev.creditprocessing.repository.PaymentRegistryRepository;
import roman.dev.creditprocessing.repository.ProductRegistryRepository;
import roman.dev.creditprocessing.service.ClientDataService;
import roman.dev.creditprocessing.service.ProductRegistryService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductRegistryServiceImpl implements ProductRegistryService {
    private final ProductRegistryRepository productRegistryRepository;
    private final PaymentRegistryRepository paymentRegistryRepository;
    private final ClientDataService clientDataService;
    @Value("${credit.limit}")
    private static BigDecimal creditLimit = BigDecimal.valueOf(10000); // лимит из ТЗ


    @KafkaListener(topics = "client_credit_products", groupId = "credit-processing-group")
    @Transactional
    public void processCreditProductMessage(ClientProductMessageDTO message) {
        ClientInfoDTO clientInfo = clientDataService.getClientInfo(String.valueOf(message.getClientId()));

        // Проверка существующих кредитов
        List<PaymentRegistryEntity> existingCredits = paymentRegistryRepository
                .findByClientIdAndProductIdIn(message.getClientId(), List.of("IPO", "PC", "AC"));

        List<PaymentRegistryEntity> payment = paymentRegistryRepository.findByClientIdAndProductIdIn(message.getClientId(), List.of("IPO", "PC", "AC"));
        BigDecimal totalCreditAmount = payment == null || payment.isEmpty()
                ? BigDecimal.ZERO
                : payment.stream()
                .map(PaymentRegistryEntity::getAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        if (totalCreditAmount.compareTo(creditLimit) > 0) {
            throw new RuntimeException("Credit limit exceeded for client: " + clientInfo.getFirstName());
        }

        boolean hasOverdue = paymentRegistryRepository.existsByProductRegistryIdInAndExpiredTrue(
                existingCredits.stream()
                        .map(entity -> entity.getProductRegistryId())
                        .toList()
        );
        if (hasOverdue) {
            throw new RuntimeException("Client has overdue payments: " + clientInfo.getFirstName());
        }

        ProductRegistryEntity productRegistry = new ProductRegistryEntity();
        productRegistry.setClientId(message.getClientId());
        productRegistry.setProductId(message.getProductId());
        productRegistry.setOpenDate(LocalDateTime.now());

        productRegistry = productRegistryRepository.save(productRegistry);

        createPaymentSchedule(productRegistry, BigDecimal.valueOf(0), BigDecimal.valueOf(7), 12);
    }

    private void createPaymentSchedule(ProductRegistryEntity productRegistry, BigDecimal amount,
                                       BigDecimal interestRate, int monthCount) {
        BigDecimal monthlyRate = interestRate.divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);
        BigDecimal onePlusRate = BigDecimal.ONE.add(monthlyRate);
        BigDecimal ratePowerN = onePlusRate.pow(monthCount);
        BigDecimal annuityPayment = amount.multiply(
                monthlyRate.multiply(ratePowerN)
                        .divide(ratePowerN.subtract(BigDecimal.ONE), 10, RoundingMode.HALF_UP)
        );

        BigDecimal remainingDebt = amount;
        LocalDate paymentDate = LocalDate.now().plusMonths(1);

        for (int i = 0; i < monthCount; i++) {
            BigDecimal interestAmount = remainingDebt.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
            BigDecimal debtAmount = annuityPayment.subtract(interestAmount).setScale(2, RoundingMode.HALF_UP);
            remainingDebt = remainingDebt.subtract(debtAmount).setScale(2, RoundingMode.HALF_UP);

            PaymentRegistryEntity payment = new PaymentRegistryEntity();
            payment.setProductRegistryId(productRegistry.getId());
            payment.setPaymentDate(paymentDate.atStartOfDay());
            payment.setAmount(annuityPayment);
            payment.setInterestRateAmount(interestAmount);
            payment.setDebtAmount(debtAmount);
            payment.setExpired(false);
            payment.setPaymentExpirationDate(paymentDate.plusDays(30).atStartOfDay());
            paymentRegistryRepository.save(payment);

            paymentDate = paymentDate.plusMonths(1);
        }

        log.info("Created payment schedule for productRegistryId: {}", productRegistry.getId());
    }
}

package roman.dev.accountprocessing.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.payment.PaymentMessageDTO;
import roman.dev.accountprocessing.service.Impl.PaymentServiceImpl;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaPaymentConsumer {

    private final PaymentServiceImpl paymentService;

    @KafkaListener(topics = "client_payments", groupId = "${spring.kafka.consumer.payment-group-id}")
    public void consume(String key, PaymentMessageDTO message) {
        try {
            UUID.fromString(key);
            log.info("Received message from client_payments topic with key: {} and payload: {}", key, message);
            paymentService.paymentProcess(message);
        } catch (Exception e) {
            log.error("Error processing message from client_products topic: {}", message, e);
        }
    }
}
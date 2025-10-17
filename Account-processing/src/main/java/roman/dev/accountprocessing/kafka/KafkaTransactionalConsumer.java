package roman.dev.accountprocessing.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.transaction.TransactionMessageDTO;
import roman.dev.accountprocessing.service.Impl.TransactionServiceImpl;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaTransactionalConsumer {

    private final TransactionServiceImpl transactionService;

    @KafkaListener(topics = "client_transactions", groupId = "${spring.kafka.consumer.transaction-group-id}")
    public void consume(String key, TransactionMessageDTO message) {
        try {
            UUID.fromString(key);
            log.info("Received message from client_transactions topic with key: {} and payload: {}", key, message);
            transactionService.transactionProcess(message);
        } catch (IllegalArgumentException e) {
            log.error("Invalid UUID key: {} for message: {}", key, message, e);
        } catch (Exception e) {
            log.error("Error processing message from client_transactions topic: {}", message, e);
        }
    }
}
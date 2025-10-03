package roman.dev.accountprocessing.kafka;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.transaction.TransactionCreateDTO;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaTransactionalConsumer {


    @KafkaListener(topics = "client_transactions", groupId = "${spring.kafka.consumer.transaction-group-id}")
    public void consume(TransactionCreateDTO message) {
        // будем слушать транзакции
    }
}
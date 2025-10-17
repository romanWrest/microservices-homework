package roman.dev.creditprocessing.kafka;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
@Slf4j
@RequiredArgsConstructor
public class KafkaClientCreditProductConsumer {


    @KafkaListener(topics = "client_cards", groupId = "${spring.kafka.consumer.card-group-id}")
    public void consume(Object message) {
        try {
            log.info("Received message from client_cards topic: {}", message);
        } catch (Exception e) {
            log.error("Error processing message from client_cards topic: {}", message, e);
        }
    }
}

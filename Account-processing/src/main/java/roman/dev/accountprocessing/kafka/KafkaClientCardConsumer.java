package roman.dev.accountprocessing.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.card.CardCreateDTO;
import roman.dev.accountprocessing.service.Impl.CardServiceImpl;

@Component
@Slf4j
@RequiredArgsConstructor
public class KafkaClientCardConsumer {
    //Можно вообще это все(3 шт) превратить в один консьюмер, но пока оставлю как есть

    //upd: так и сделаю
    private final CardServiceImpl cardService;

    @KafkaListener(topics = "client_cards", groupId = "${spring.kafka.consumer.card-group-id}")
    public void consume(CardCreateDTO message) {
        try {
            log.info("Received message from client_cards topic: {}", message);
            cardService.processCardCreation(message);
        } catch (Exception e) {
            log.error("Error processing message from client_cards topic: {}", message, e);
        }
    }
}

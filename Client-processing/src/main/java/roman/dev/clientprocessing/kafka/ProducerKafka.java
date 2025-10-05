package roman.dev.clientprocessing.kafka;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import roman.dev.clientprocessing.DTO.Card.CardCreateDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;


@Component
@Slf4j
@RequiredArgsConstructor
public class ProducerKafka {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendToClientProducts(ClientProductResponseDTO message) {
        try {
            kafkaTemplate.send("client_products", message);
            log.info("Sent message to client_products topic: {}", message);
        } catch (Exception e) {
            log.error("Failed to send message to client_products topic: {}", message, e);
            throw e;
        }
    }

    public void sendToClientCreditProducts(ClientProductResponseDTO message) {
        try {
            kafkaTemplate.send("client_credit_products", message);
            log.info("Sent message to client_credit_products topic: {}", message);
        } catch (Exception e) {
            log.error("Failed to send message to client_credit_products topic: {}", message, e);
            throw e;
        }
    }

    public void sendToClientCards(CardCreateDTO message) {
        try {
            kafkaTemplate.send("client_cards", message.getCardId(), message);
            log.info("Sent message to client_cards topic: {}", message);
        } catch (Exception e) {
            log.error("Failed to send message to client_cards topic: {}", message, e);
            throw e;
        }
    }
}

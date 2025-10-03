package roman.dev.accountprocessing.kafka;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import roman.dev.accountprocessing.DTO.ClientProduct.ClientProductMessage;
import roman.dev.accountprocessing.service.Impl.AccountServiceImpl;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaClientProductConsumer {

    private final AccountServiceImpl accountService;
    
    @KafkaListener(topics = "client_products", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(ClientProductMessage message) {
        try {
            log.info("Received message from client_products topic: {}", message);
            accountService.registerClientProductMessage(message);
        } catch (Exception e) {
            log.error("Error processing message from client_products topic: {}", message, e);
        }
    }
}
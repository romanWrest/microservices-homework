package roman.dev.clientprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import roman.dev.clientprocessing.DTO.Card.CardCreateDTO;
import roman.dev.clientprocessing.kafka.ProducerKafka;
import roman.dev.clientprocessing.service.CardService;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    // будет просто отправлять в топик с и если вдруг такого AccountId не существует,
    // то создастся в МС ACCOUNT-PROCESSING и в нем же выведутсяя логи, а если уже есть, то перезапишется

    private final ProducerKafka producer;
    private static final String CLIENT_CARDS_TOPIC = "client_cards";

    // в ТЗ не прописано создать топик card_creation_result(или DLQ)) поэтому вернем просто то что пришло
    @Override
    public CardCreateDTO createCardRequest(CardCreateDTO request) {
        producer.sendToClientCards(request);
        return request;
    }
}

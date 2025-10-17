package roman.dev.clientprocessing.service;

import roman.dev.clientprocessing.DTO.Card.CardCreateDTO;

// в ТЗ не прописано создать топик card_creation_result поэтому вернем просто то что пришло
public interface CardService {
    CardCreateDTO createCardRequest(CardCreateDTO request);
}


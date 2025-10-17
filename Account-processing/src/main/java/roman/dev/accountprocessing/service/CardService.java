package roman.dev.accountprocessing.service;

import roman.dev.accountprocessing.DTO.card.CardCreateDTO;

public interface CardService {
    void processCardCreation(CardCreateDTO message);
}

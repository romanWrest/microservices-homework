package roman.dev.accountprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import roman.dev.accountprocessing.DTO.card.CardCreateDTO;
import roman.dev.accountprocessing.Entity.AccountEntity;
import roman.dev.accountprocessing.Entity.CardEntity;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;
import roman.dev.accountprocessing.mapper.CardMapper;
import roman.dev.accountprocessing.repository.AccountRepository;
import roman.dev.accountprocessing.repository.CardRepository;
import roman.dev.accountprocessing.service.CardService;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final AccountRepository accountRepository;
    private final CardMapper cardMapper;

    @Override
    // сообщим только тут в логах, если вдруг карта не создастя по ЛЮБЫМ причинам
    // мельком видел про DLQ, так что копал бы в эту сторону, если бы нужно было сообщить продюсеру об ошибке
    //еще раз пересмотрю лекции по kafka, так как до этого я с ней глубоко не работал
    public void processCardCreation(CardCreateDTO message) {
        Long accountId = message.getAccountId();
        log.info("Processing card creation message for accountId: {}", accountId);

        Optional<AccountEntity> accountOptional = accountRepository.findById(accountId);
        if (accountOptional.isEmpty()) {
            log.error("Account not found for accountId: {}", accountId);
            throw new IllegalArgumentException("Account with ID " + accountId + " does not exist");
        }

        AccountEntity account = accountOptional.get();
        AccountStatus status = account.getStatus();
        log.info("Account found with status: {}", status);

        switch (status) {
            case ACTIVE:
            case PENDING:
                CardEntity card = cardMapper.toEntity(message);
                cardRepository.save(card);
                log.info("Card created successfully for accountId: {}, cardId: {}", accountId, message.getCardId());
                break;

            case BLOCKED:
            case CLOSED:
            case FROZEN:
            case OVERDRAWN:
                log.warn("Card creation rejected for accountId: {} due to account status: {}", accountId, status);
                break;

            default:
                log.error("Unknown account status: {} for accountId: {}", status, accountId);
                throw new IllegalStateException("Unknown account status: " + status);
        }
    }
}

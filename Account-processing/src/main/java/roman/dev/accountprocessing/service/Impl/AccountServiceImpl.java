package roman.dev.accountprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import roman.dev.accountprocessing.DTO.ClientProduct.ClientProductMessage;
import roman.dev.accountprocessing.Entity.AccountEntity;
import roman.dev.accountprocessing.repository.AccountRepository;
import roman.dev.accountprocessing.service.AccountService;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public void registerClientProductMessage(ClientProductMessage message) {
        log.info("Processing client product message for clientId: {} and productId: {}",
                message.getClientId(), message.getProductId());
        try {
            AccountEntity accountEntity = new AccountEntity();
            accountEntity.setClientId(message.getClientId());
            accountEntity.setProductId(message.getProductId());
            accountEntity.setBalance(BigDecimal.valueOf(10000));

            try {
                accountRepository.save(accountEntity);
                log.info("Successfully saved account for clientId: {} and productId: {}",
                        message.getClientId(), message.getProductId());
            } catch (Exception e) {
                log.error("Failed to save account for clientId: {} and productId: {}. Error: {}",
                        message.getClientId(), message.getProductId(), e.getMessage());
                throw e;
            }
        } catch (Exception e) {
            log.error("Failed to process client product message for clientId: {}. Error: {}",
                    message.getClientId(), e.getMessage());
            throw e;
        }
    }
}
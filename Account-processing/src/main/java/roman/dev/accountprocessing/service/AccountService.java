package roman.dev.accountprocessing.service;

import roman.dev.accountprocessing.DTO.ClientProduct.ClientProductMessage;

public interface AccountService {
    void registerClientProductMessage(ClientProductMessage message);
}

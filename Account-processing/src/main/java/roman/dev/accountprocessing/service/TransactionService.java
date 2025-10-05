package roman.dev.accountprocessing.service;

import roman.dev.accountprocessing.DTO.transaction.TransactionMessageDTO;

public interface TransactionService {
    void transactionProcess(TransactionMessageDTO messageDTO);
}

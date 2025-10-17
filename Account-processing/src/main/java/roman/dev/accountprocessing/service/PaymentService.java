package roman.dev.accountprocessing.service;

import roman.dev.accountprocessing.DTO.payment.PaymentMessageDTO;

public interface PaymentService {
    void paymentProcess(PaymentMessageDTO paymentMessageDTO);
}

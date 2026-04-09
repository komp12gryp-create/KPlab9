package payment.service;

import payment.model.TransactionResult;

public interface PaymentProcessor {
    TransactionResult process();
}

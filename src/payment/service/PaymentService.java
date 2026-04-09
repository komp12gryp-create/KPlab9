package payment.service;

import payment.model.TransactionResult;

import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    private final List<PaymentProcessor> processors = new ArrayList<>();

    public void addPayment(PaymentProcessor processor) {
        processors.add(processor);
    }

    public List<TransactionResult> processAll() {
        List<TransactionResult> results = new ArrayList<>();
        for (PaymentProcessor processor : processors) {
            results.add(processor.process());
        }
        return results;
    }
}

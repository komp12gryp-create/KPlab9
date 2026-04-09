package payment.model;

import payment.service.PaymentDisplay;
import payment.service.PaymentProcessor;
import payment.service.PaymentValidator;

public abstract class Payment implements PaymentProcessor, PaymentDisplay, PaymentValidator {
    private final double amount;
    private final Currency currency;

    protected Payment(double amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    protected String formatAmount() {
        return String.format("%.2f %s", amount, currency.getSymbol());
    }

    @Override
    public boolean validate() {
        return amount > 0;
    }
}

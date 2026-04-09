package payment.model;

import java.util.UUID;

public class CardPayment extends Payment {
    private final String cardNumber;
    private final String cardHolder;

    public CardPayment(double amount, Currency currency, String cardNumber, String cardHolder) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    @Override
    public TransactionResult process() {
        if (!validate()) {
            return new TransactionResult(TransactionStatus.FAILED, null,
                    "Валідація картки не пройдена");
        }
        String txId = "CARD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new TransactionResult(TransactionStatus.SUCCESS, txId,
                "Оплата карткою " + getMaskedCard() + " на суму " + formatAmount() + " успішна");
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Банківська картка] %s | Власник: %s | Сума: %s",
                getMaskedCard(), cardHolder, formatAmount());
    }

    @Override
    public boolean validate() {
        return super.validate()
                && cardNumber != null && cardNumber.replaceAll("\\s", "").length() == 16
                && cardHolder != null && !cardHolder.isBlank();
    }

    private String getMaskedCard() {
        String digits = cardNumber.replaceAll("\\s", "");
        return "**** **** **** " + digits.substring(digits.length() - 4);
    }
}

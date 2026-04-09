package payment.model;

import java.util.UUID;

public class WalletPayment extends Payment {
    private final String walletId;
    private final String providerName;

    public WalletPayment(double amount, Currency currency, String walletId, String providerName) {
        super(amount, currency);
        this.walletId = walletId;
        this.providerName = providerName;
    }

    public String getWalletId() {
        return walletId;
    }

    public String getProviderName() {
        return providerName;
    }

    @Override
    public TransactionResult process() {
        if (!validate()) {
            return new TransactionResult(TransactionStatus.FAILED, null,
                    "Валідація гаманця не пройдена");
        }
        String txId = "WALLET-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new TransactionResult(TransactionStatus.SUCCESS, txId,
                "Оплата через " + providerName + " (ID: " + walletId + ") на суму " + formatAmount() + " успішна");
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Електронний гаманець] %s | ID: %s | Сума: %s",
                providerName, walletId, formatAmount());
    }

    @Override
    public boolean validate() {
        return super.validate()
                && walletId != null && !walletId.isBlank()
                && providerName != null && !providerName.isBlank();
    }
}

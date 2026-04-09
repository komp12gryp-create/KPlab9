package payment.model;

import java.util.UUID;

public class CryptoPayment extends Payment {
    private final String walletAddress;
    private final String network;

    public CryptoPayment(double amount, Currency currency, String walletAddress, String network) {
        super(amount, currency);
        this.walletAddress = walletAddress;
        this.network = network;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public String getNetwork() {
        return network;
    }

    @Override
    public TransactionResult process() {
        if (!validate()) {
            return new TransactionResult(TransactionStatus.FAILED, null,
                    "Валідація криптоплатежу не пройдена");
        }
        String txId = "CRYPTO-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new TransactionResult(TransactionStatus.SUCCESS, txId,
                "Криптоплатіж через " + network + " на адресу " + getMaskedAddress() + " на суму " + formatAmount() + " успішно");
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[Криптовалюта] Мережа: %s | Адреса: %s | Сума: %s",
                network, getMaskedAddress(), formatAmount());
    }

    @Override
    public boolean validate() {
        return super.validate()
                && walletAddress != null && walletAddress.length() >= 10
                && network != null && !network.isBlank();
    }

    private String getMaskedAddress() {
        return walletAddress.substring(0, 6) + "..." + walletAddress.substring(walletAddress.length() - 4);
    }
}

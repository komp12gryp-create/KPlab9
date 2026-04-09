package payment;

import payment.model.*;
import payment.service.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();

        payments.add(new CardPayment(1500.00, Currency.UAH,
                "4111 1111 1111 1234", "Іваненко Артем"));

        payments.add(new WalletPayment(250.50, Currency.USD,
                "wallet-98765", "PayPal"));

        payments.add(new CryptoPayment(0.05, Currency.USD,
                "0xABCDEF1234567890ABCD", "Ethereum"));

        payments.add(new CardPayment(-100.00, Currency.EUR,
                "1234", ""));

        TransactionDisplayService displayService = new TransactionDisplayService();
        displayService.displayAll(payments);

        ValidationService validationService = new ValidationService();
        List<String> errors = validationService.validateAll(payments);
        if (!errors.isEmpty()) {
            System.out.println("\n⚠ Помилки валідації:");
            for (String error : errors) {
                System.out.println("  • " + error);
            }
        }

        PaymentService paymentService = new PaymentService();
        for (Payment payment : payments) {
            paymentService.addPayment(payment);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("           РЕЗУЛЬТАТИ ОБРОБКИ");
        System.out.println("=".repeat(60));
        List<TransactionResult> results = paymentService.processAll();
        for (TransactionResult result : results) {
            System.out.println("  [" + result.getStatus() + "] " + result.getMessage());
            if (result.getTransactionId() != null) {
                System.out.println("    TX ID: " + result.getTransactionId());
            }
        }
        System.out.println("=".repeat(60));
    }
}

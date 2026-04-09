package payment.service;

import java.util.List;

public class TransactionDisplayService {
    public void displayAll(List<? extends PaymentDisplay> payments) {
        System.out.println("=".repeat(60));
        System.out.println("           ІНФОРМАЦІЯ ПРО ТРАНЗАКЦІЇ");
        System.out.println("=".repeat(60));
        for (PaymentDisplay payment : payments) {
            System.out.println("  " + payment.getDisplayInfo());
        }
        System.out.println("=".repeat(60));
    }
}

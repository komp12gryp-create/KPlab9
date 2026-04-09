package payment.model;

public class TransactionResult {
    private final TransactionStatus status;
    private final String transactionId;
    private final String message;

    public TransactionResult(TransactionStatus status, String transactionId, String message) {
        this.status = status;
        this.transactionId = transactionId;
        this.message = message;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "TransactionResult{" +
                "status=" + status +
                ", transactionId='" + transactionId + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}

package payment;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

// IMMUTABLE: final class, final fields, no setters
public final class Transaction {
    // AtomicInteger so ids stay unique even if many threads create transactions
    private static final AtomicInteger counter = new AtomicInteger(0);

    private final String transactionId;
    private final double amount;
    private final TransactionStatus status;

    public Transaction(double amount) {
        if (amount < 0) throw new InvalidTransactionException("Amount cannot be negative: " + amount);
        this.transactionId = "T-" + counter.incrementAndGet();
        this.amount = amount;
        this.status = TransactionStatus.PENDING;
    }

    // Private constructor used to make copies with the SAME id
    private Transaction(String transactionId, double amount, TransactionStatus status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    // "Settling" returns a NEW object, the original is untouched
    public Transaction settle() {
        return new Transaction(transactionId, amount, TransactionStatus.SETTLED);
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public TransactionStatus getStatus() { return status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction other)) return false;
        return transactionId.equals(other.transactionId);
    }

    @Override
    public int hashCode() { return Objects.hash(transactionId); }

    @Override
    public String toString() { return transactionId + "(" + amount + ", " + status + ")"; }
}

package payment;

// Unchecked (extends RuntimeException)
public class InvalidTransactionException extends RuntimeException {
    public InvalidTransactionException(String message) { super(message); }
}

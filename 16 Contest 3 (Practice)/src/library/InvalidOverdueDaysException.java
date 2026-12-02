package library;

public class InvalidOverdueDaysException extends IllegalArgumentException {
    public InvalidOverdueDaysException(String message) {
        super(message);
    }
}

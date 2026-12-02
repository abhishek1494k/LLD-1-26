package payment;

// Checked (extends Exception) -> callers are forced to handle it
public class GatewayException extends Exception {
    public GatewayException(String message, Throwable cause) { super(message, cause); }
}

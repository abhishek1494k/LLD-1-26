package poll;

public class InvalidVoteException extends IllegalArgumentException {
    public InvalidVoteException(String message) {
        super(message);
    }
}

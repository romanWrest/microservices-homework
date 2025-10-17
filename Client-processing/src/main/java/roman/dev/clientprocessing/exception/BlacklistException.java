package roman.dev.clientprocessing.exception;

public class BlacklistException extends RuntimeException {
    public BlacklistException(String message) {
        super(message);
    }
}
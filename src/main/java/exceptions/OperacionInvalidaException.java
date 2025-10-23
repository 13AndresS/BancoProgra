/**
 * Exception thrown when an invalid operation is attempted on an account.
 */
public class OperacionInvalidaException extends Exception {
    public OperacionInvalidaException(String message) {
        super(message);
    }

    public OperacionInvalidaException(String message, Throwable cause) {
        super(message, cause);
    }
}
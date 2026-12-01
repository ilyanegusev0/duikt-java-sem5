package exception;

public class NegativeArgumentException extends IllegalArgumentException {

    public NegativeArgumentException() {
        super();
    }

    public NegativeArgumentException(String message) {
        super(message);
    }

    public NegativeArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    public NegativeArgumentException(Throwable cause) {
        super(cause);
    }
}
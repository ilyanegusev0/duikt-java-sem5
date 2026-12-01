package exception;

public class NegativeIntegerArgumentException extends NegativeArgumentException {

    public NegativeIntegerArgumentException() {
        super();
    }

    public NegativeIntegerArgumentException(String message) {
        super(message);
    }

    public NegativeIntegerArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    public NegativeIntegerArgumentException(Throwable cause) {
        super(cause);
    }
}
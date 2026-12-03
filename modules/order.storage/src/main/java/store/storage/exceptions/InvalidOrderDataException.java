package store.storage.exceptions;

public class InvalidOrderDataException extends RuntimeException {

    public InvalidOrderDataException() {
        super();
    }

    public InvalidOrderDataException(String message) {
        super(message);
    }
}
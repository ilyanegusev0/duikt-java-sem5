package exception;

public class NumericOverflowException extends ArithmeticException {

    public NumericOverflowException() {
        super();
    }

    public NumericOverflowException(String message) {
        super(message);
    }
}
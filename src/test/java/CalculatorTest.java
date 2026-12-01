import exception.DivisionByZeroException;
import exception.NegativeArgumentException;
import exception.NegativeIntegerArgumentException;
import exception.NumericOverflowException;
import model.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testBasicOperations() {
        assertEquals(3, calculator.add(1, 2));
        assertEquals(-1, calculator.subtract(3, 4));
        assertEquals(30, calculator.multiply(5, 6));
        assertEquals(0.875, calculator.divide(7, 8));
        assertEquals(9, calculator.modulo(9, 10));
    }

    @Test
    void testDivisionByZeroException() {
        assertThrows(DivisionByZeroException.class, () -> calculator.gamma(0));
        assertThrows(DivisionByZeroException.class, () -> calculator.divide(1, 0));
        assertThrows(DivisionByZeroException.class, () -> calculator.modulo(2, 0));
    }

    @Test
    void testNegativeArgumentException() {
        assertThrows(NegativeArgumentException.class, () -> calculator.sqrt(-1));
    }

    @Test
    void testNegativeIntegerArgumentException() {
        assertThrows(NegativeIntegerArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(NegativeIntegerArgumentException.class, () -> calculator.gamma(-2));
    }

    @Test
    void testNumericOverflowException(){
        assertThrows(NumericOverflowException.class, () -> calculator.factorial(171));
        assertThrows(NumericOverflowException.class, () -> calculator.gamma(172));
    }
}

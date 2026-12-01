import exception.InvalidInputException;
import model.Calculator;
import model.CalculatorUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorUITest {

    Calculator calculator;
    CalculatorUI ui;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
        ui = new CalculatorUI(calculator);
    }

    @Test
    void testBasicExpressions() {
        assertEquals(7.0, ui.calculate("4 + 3"));
        assertEquals(6.0, ui.calculate("10 - 4"));
        assertEquals(15.0, ui.calculate("3 * 5"));
        assertEquals(2.5, ui.calculate("5 / 2"));
        assertEquals(1.0, ui.calculate("10 % 3"));
    }

    @Test
    void testComplexExpressionsAndFunctions() {
        assertEquals(14.0, ui.calculate("2 + 3 * 4"), 1e-9);
        assertEquals(20.0, ui.calculate("(2 + 3) * 4"), 1e-9);
        assertEquals(-5.0, ui.calculate("-2 - 3"), 1e-9);
        assertEquals(3.0, ui.calculate("sqrt(9)"), 1e-9);
        assertEquals(120.0, ui.calculate("5!"), 1e-9);
        assertEquals(24.0, ui.calculate("gamma(5)"), 1e-9);
    }

    @Test
    void testInvalidInputException() {

        assertThrows(InvalidInputException.class, () -> ui.calculate("abc + 2"));
        assertThrows(InvalidInputException.class, () -> ui.calculate("2 + _"));
        assertThrows(InvalidInputException.class, () -> ui.calculate("(2 + 3"));
    }
}

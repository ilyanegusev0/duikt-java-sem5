import model.Calculator;
import model.CalculatorUI;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        CalculatorUI cui = new CalculatorUI(calculator);

        cui.start();
    }
}

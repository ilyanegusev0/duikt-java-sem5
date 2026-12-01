package model;

import exception.DivisionByZeroException;
import exception.InvalidInputException;
import exception.NegativeArgumentException;
import exception.NumericOverflowException;

import java.util.*;

import static util.Color.*;

public class CalculatorUI {
    private static final String OPERATORS = "+-*/%!";


    private final Calculator calc;
    private final Scanner scanner;
    private final List<Entry> history = new ArrayList<>();


    public CalculatorUI(Calculator calc) {
        this.calc = calc;
        this.scanner = new Scanner(System.in);
    }


    public void start() {
        while (true) {

            String marker = history.isEmpty()
                    ? "> "
                    : "[" + GREEN + format(history.getLast().res) + CYAN + "]> ";

            System.out.print("" + CYAN + BOLD + marker + RESET);

            if (!scanner.hasNextLine())
                break;

            String in = scanner.nextLine().trim().replaceAll("=$", "").trim();
            if (in.isEmpty())
                continue;

            switch (in.toLowerCase()) {
                case "exit", "quit", "q" -> {
                    scanner.close();
                    return;
                }
                case "history", "hs" -> printHistory();
                case "undo", "u" -> {
                    if (!history.isEmpty())
                        history.removeLast();
                }
                case "clear", "c" -> history.clear();
                default -> {
                    if (!history.isEmpty() && isOperator(in.charAt(0)))
                        in = format(history.getLast().res) + " " + in;

                    evaluate(in);
                }
            }
            System.out.println();
        }
        scanner.close();
    }

    private void evaluate(String expr) {
        try {
            List<String> steps = new ArrayList<>();

            double res = calculate(expr, steps);
            if (steps.size() > 1) {
                for (int i = 0; i < steps.size(); i++)
                    System.out.println("\t" + GRAY + (i + 1) + ") " + steps.get(i) + RESET);
            }

            history.add(new Entry(expr, res));
            System.out.println("\t" + GREEN + BOLD + "= " + format(res) + RESET);
        } catch (InvalidInputException | DivisionByZeroException | NumericOverflowException |
                 NegativeArgumentException e) {
            printError(e.getMessage());
        } finally {
            System.out.println("\t" + GRAY + "Request processing completed." + RESET);
        }
    }

    public double calculate(String expr) {
        return calculate(expr, new ArrayList<>());
    }

    public double calculate(String expr, List<String> steps) {
        return evaluateRPN(toRPN(tokenize(expr)), steps);
    }

    private List<String> tokenize(String raw) {
        List<String> tokens = new ArrayList<>();

        String expr = raw.toLowerCase().replaceAll("\\s+", "");
        for (int i = 0; i < expr.length(); ) {
            char c = expr.charAt(i);

            if (isDoubleChar(c)) {
                int start = i;
                while (i < expr.length() && isDoubleChar(expr.charAt(i)))
                    i++;
                String num = expr.substring(start, i);

                if (num.indexOf('.') != num.lastIndexOf('.'))
                    throw new InvalidInputException("Invalid number format: " + num);

                tokens.add(num);
            } else if (isLetterChar(c)) {
                int start = i;
                while (i < expr.length() && isLetterChar(expr.charAt(i)))
                    i++;
                String word = expr.substring(start, i);

                if (word.equals("sqrt") || word.equals("gamma")) {
                    tokens.add(word);
                } else {
                    throw new InvalidInputException("Unknown identifier: " + word);
                }
            } else if (c == '-') {
                String op = tokens.isEmpty() || "(".equals(tokens.getLast()) || "+-*/%".contains(tokens.getLast())
                        ? "u-"
                        : "-";
                tokens.add(op);
                i++;
            } else if (isOperator(c) || isParenthesis(c)) {
                tokens.add(String.valueOf(c));
                i++;
            } else {
                throw new InvalidInputException("Unexpected character: '" + c + "'");
            }
        }

        return tokens;
    }

    private List<String> toRPN(List<String> tokens) {
        List<String> out = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();

        for (String t : tokens) {
            if (isDouble(t) || t.equals("!"))
                out.add(t);
            else if (t.equals("sqrt") || t.equals("gamma") || t.equals("("))
                stack.push(t);
            else if (t.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("("))
                    out.add(stack.pop());

                if (stack.isEmpty())
                    throw new InvalidInputException("Mismatched parentheses: missing '('");

                stack.pop();

                if (!stack.isEmpty() && (stack.peek().equals("sqrt") || stack.peek().equals("gamma")))
                    out.add(stack.pop());
            } else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(t))
                    out.add(stack.pop());

                stack.push(t);
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().equals("("))
                throw new InvalidInputException("Mismatched parentheses: missing ')'");

            out.add(stack.pop());
        }

        return out;
    }

    private double evaluateRPN(List<String> rpn, List<String> steps) {
        Deque<Double> stack = new ArrayDeque<>();

        for (String t : rpn) {
            if (isDouble(t)) {
                stack.push(Double.parseDouble(t));
            } else if (t.equals("u-")) {
                if (stack.isEmpty())
                    throw new InvalidInputException("Invalid unary minus");

                stack.push(calc.multiply(-1.0, stack.pop()));
            } else if (t.equals("!") || t.equals("sqrt") || t.equals("gamma")) {
                if (stack.isEmpty())
                    throw new InvalidInputException("Missing operand for " + t);

                double a = stack.pop();
                double res = switch (t) {
                    case "!" -> calc.factorial(a);
                    case "sqrt" -> calc.sqrt(a);
                    default -> calc.gamma(a);
                };

                String op = t.equals("!")
                        ? format(a) + "!"
                        : t + "(" + format(a) + ")" + " = " + format(res);

                steps.add(op);
                stack.push(res);
            } else {
                if (stack.size() < 2)
                    throw new InvalidInputException("Invalid expression syntax");

                double b = stack.pop(), a = stack.pop();
                double res = switch (t) {
                    case "+" -> calc.add(a, b);
                    case "-" -> calc.subtract(a, b);
                    case "*" -> calc.multiply(a, b);
                    case "/" -> calc.divide(a, b);
                    default -> calc.modulo(a, b);
                };

                steps.add(format(a) + " " + t + " " + format(b) + " = " + format(res));
                stack.push(res);
            }
        }
        if (stack.size() != 1)
            throw new InvalidInputException("Invalid expression syntax");

        return stack.pop();
    }

    private int precedence(String op) {
        return switch (op) {
            case "+", "-" -> 1;
            case "*", "/", "%" -> 2;
            case "u-" -> 3;
            default -> 0;
        };
    }

    private boolean isDouble(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String format(double value) {
        return (value == (long) value && Math.abs(value) < 1e15)
                ? String.valueOf((long) value)
                : String.valueOf(value);
    }

    private void printHistory() {
        if (history.isEmpty())
            return;

        System.out.println(YELLOW + "\t--- History ---");
        for (int i = 0; i < history.size(); i++)
            System.out.println("\t" + (i + 1) + ") " + history.get(i).expr + " = " + format(history.get(i).res));

        System.out.print(RESET);
    }

    private void printError(String message) {
        System.out.println("\t" + RED + message + RESET);
    }

    private boolean isDoubleChar(char c) {
        return Character.isDigit(c) || c == '.';
    }

    private boolean isLetterChar(char c) {
        return Character.isLetter(c);
    }

    private boolean isOperator(char c) {
        return OPERATORS.indexOf(c) != -1;
    }

    private boolean isParenthesis(char c) {
        return c == '(' || c == ')';
    }

    private record Entry(String expr, double res) {
    }
}
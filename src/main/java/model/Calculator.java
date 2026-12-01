package model;

import exception.DivisionByZeroException;
import exception.NegativeArgumentException;
import exception.NegativeIntegerArgumentException;
import exception.NumericOverflowException;

public class Calculator {

    // Basics

    public double add(double a, double b) throws ArithmeticException {

        return a + b;
    }

    public double subtract(double a, double b) throws ArithmeticException {

        return a - b;
    }

    public double multiply(double a, double b) throws ArithmeticException {

        return a * b;
    }

    public double divide(double a, double b) throws ArithmeticException {

        if (b == 0) {
            throw new DivisionByZeroException("Divisor cannot be zero");
        }
        return a / b;
    }

    public double modulo(double a, double b) {

        if (b == 0) {
            throw new DivisionByZeroException("Modulo divisor cannot be zero");
        }

        return a % b;
    }

    // Advanced

    public double sqrt(double a) {

        if (a < 0) {
            throw new NegativeArgumentException("Square root argument cannot be negative");
        }

        return Math.sqrt(a);
    }

    public double factorial(double n) {

        if (n < 0 && modulo(n, 1.0) == 0) {
            throw new NegativeIntegerArgumentException("Factorial argument cannot be a negative integer");
        }

        double result;
        if (modulo(n, 1.0) == 0) {
            result = 1.0;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
        } else {
            result = gamma(n + 1.0);
        }

        if (Double.isInfinite((result))) {
            throw new NumericOverflowException("Result exceeds double limit");
        }

        return result;
    }

    public double gamma(double z) {

        if (z == 0) {
            throw new DivisionByZeroException("Gamma function is undefined for zero");
        }
        if (z < 0 && modulo(z, 1.0) == 0) {
            throw new NegativeIntegerArgumentException("Gamma function is undefined for non-positive integers");
        }

        if (z < 0.5) {
            return Math.PI / (Math.sin(Math.PI * z) * gamma(1.0 - z));
        }

        double[] p = {
                676.5203681218851,
                -1259.1392167224028,
                771.32342877765313,
                -176.61502916214059,
                12.507343278686905,
                -0.13857109526572012,
                9.9843695780195716e-6,
                1.5056327351493116e-7
        };

        z -= 1.0;
        double x = 0.99999999999980993;
        for (int i = 0; i < p.length; i++) {
            x += p[i] / (z + i + 1);
        }

        double t = z + p.length - 0.5;
        double result = Math.sqrt(2.0 * Math.PI) * Math.pow(t, z + 0.5) * Math.exp(-t) * x;

        if (Double.isInfinite(result)) {
            throw new NumericOverflowException("Result exceeds double limit");
        }

        return result;
    }
}
package calculator;

/**
 * A calculator implementing the operations defined by the unit-testing assignment.
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }

    public double power(double base, int exponent) {
        if (base == 0.0 && exponent < 0) {
            throw new IllegalArgumentException("Zero cannot be raised to a negative power");
        }
        return Math.pow(base, exponent);
    }

    public double sqrt(double x) {
        if (x < 0.0) {
            throw new IllegalArgumentException("Square root of a negative number");
        }
        return Math.sqrt(x);
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers");
        }
        if (n > 20) {
            throw new ArithmeticException("Factorial does not fit in a long");
        }

        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

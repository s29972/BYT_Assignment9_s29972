package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Checks positive, negative, zero and mixed-sign addition.
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "-2, 5, 3",
            "7, 0, 7",
            "0, 0, 0"
    })
    void addHandlesIntegers(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Checks decimal addition with floating-point rounding tolerance.
    @Test
    void addHandlesDecimals() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
        assertEquals(4.0, calculator.add(1.5, 2.5), DELTA);
    }

    // Checks that subtraction uses a minus b, including reversed order.
    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "0, 4, -4",
            "2.5, 0.5, 2"
    })
    void subtractUsesCorrectArgumentOrder(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Checks multiplication signs, zero and decimal operands.
    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiplyHandlesSignsZeroAndDecimals(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Checks exact, fractional, negative and decimal-divisor division.
    @ParameterizedTest
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "1, 0.5, 2",
            "0, 5, 0"
    })
    void divideHandlesValidInputs(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // Division by zero is undefined and must not silently return a value.
    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // Zero divided by zero is also undefined.
    @Test
    void zeroDividedByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // Checks positive exponents, negative bases and odd/even powers.
    @ParameterizedTest
    @CsvSource({
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0"
    })
    void powerHandlesPositiveExponents(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Any nonzero base raised to zero is one.
    @Test
    void powerZeroExponentReturnsOne() {
        assertEquals(1.0, calculator.power(5, 0), DELTA);
        assertEquals(1.0, calculator.power(-3, 0), DELTA);
        assertEquals(1.0, calculator.power(0, 0), DELTA);
    }

    // Checks reciprocals for negative exponents.
    @ParameterizedTest
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5"
    })
    void powerHandlesNegativeExponents(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Zero raised to a negative power is undefined.
    @Test
    void zeroToNegativePowerThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    // Checks perfect squares, an irrational result, zero and a decimal input.
    @ParameterizedTest
    @CsvSource({
            "16, 4",
            "2, 1.4142135623730951",
            "0, 0",
            "0.25, 0.5"
    })
    void sqrtHandlesNonnegativeInputs(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // A negative input has no real square root.
    @Test
    void sqrtOfNegativeNumberThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
    }

    // Checks the two base cases, typical values and the largest long-safe factorial.
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialHandlesValidInputs(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // Factorials are undefined for negative integers.
    @Test
    void factorialOfNegativeNumberThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // 21! is the first factorial that cannot be represented by a signed long.
    @Test
    void factorialOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }
}

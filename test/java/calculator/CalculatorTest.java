package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-2, -3, -5", "4, -4, 0", "0, 2.5, 2.5", "0.1, 0.2, 0.3"})
    void addReturnsSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"5, 3, 2", "3, 5, -2", "-5, -3, -2", "0, -4, 4", "2.5, 0, 2.5", "1.75, 1.75, 0"})
    void subtractPreservesOperandOrderAndSign(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"3, 4, 12", "-3, 4, -12", "-3, -4, 12", "0, 4, 0", "4, 0, 0", "2.5, 0.5, 1.25", "4, 1, 4"})
    void multiplyHandlesSignsZeroAndFractions(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"7, 2, 3.5", "2, 7, 0.2857142857142857", "-7, 2, -3.5", "7, -2, -3.5", "-7, -2, 3.5", "0, 2, 0", "1, 0.25, 4"})
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"7, 0.0", "7, -0.0", "0, 0.0", "-7, 0.0"})
    void divideRejectsZeroDivisor(double a, double zero) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, zero));
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 8", "-2, 3, -8", "-2, 4, 16", "2, 0, 1", "-2, 0, 1", "3, 1, 3", "2, -3, 0.125", "-2, -3, -0.125", "0, 3, 0", "0.5, 2, 0.25", "-1, -2147483648, 1"})
    void powerHandlesIntegerExponents(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"0.0, 0", "-0.0, 0", "0.0, -1", "-0.0, -2"})
    void powerRejectsZeroBaseWithNonpositiveExponent(double zero, int exponent) {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(zero, exponent));
    }

    @ParameterizedTest
    @CsvSource({"16, 4", "2, 1.4142135623730951", "0.25, 0.5", "0.0, 0", "-0.0, 0", "1, 1"})
    void sqrtReturnsNonnegativeRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-4.0, -0.25})
    void sqrtRejectsNegativeInput(double x) {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(x));
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "1, 1", "2, 2", "5, 120", "13, 6227020800", "20, 2432902008176640000"})
    void factorialReturnsExactLongResult(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -5, Integer.MIN_VALUE})
    void factorialRejectsNegativeInput(int n) {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(n));
    }

    @Test
    void factorialRejectsFirstOverflow() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}

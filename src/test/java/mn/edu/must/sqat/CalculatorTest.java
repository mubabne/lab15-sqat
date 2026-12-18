package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @ParameterizedTest
    @CsvSource({
        "2, 3, 6",
        "0, 9, 0",
        "-2, 3, -6",
        "-2, -3, 6",
        "2147483647, 1, 2147483647",
        "-2147483648, 1, -2147483648"
    })
    void multiplyReturnsProduct(int a, int b, int expected) {
        assertEquals(expected, calc.multiply(a, b));
    }

    @ParameterizedTest
    @CsvSource({
        "10, 2, 5",
        "-7, 2, -3",
        "7, -2, -3",
        "-7, -2, 3",
        "0, 3, 0",
        "2147483647, 1, 2147483647",
        "-2147483648, 1, -2147483648"
    })
    void divideReturnsTruncatedQuotient(int a, int b, int expected) {
        assertEquals(expected, calc.divide(a, b));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 1})
    void divideByZeroThrows(int numerator) {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> calc.divide(numerator, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"1, 4, 25.0", "0, 7, 0.0", "-1, 4, -25.0",
        "1, -4, -25.0", "-1, -4, 25.0", "1, 8, 12.5"})
    void percentOfReturnsPercentage(int a, int b, double expected) {
        assertEquals(expected, calc.percentOf(a, b), 1.0e-9);
    }

    @Test
    void percentOfReturnsZeroForZeroDenominator() {
        assertEquals(0.0, calc.percentOf(7, 0));
        assertEquals(0.0, calc.percentOf(0, 0));
    }
}

package put.io.testing.junit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void add() {
        int result = calculator.add(2,3);
        assertEquals(5, result);
        int result2 = calculator.add(0, 0);
        assertEquals(0, result2);
        int result3 = calculator.add(-1, -1);
        assertEquals(-2, result3);
    }

    @Test
    void multiply() {
        int result = calculator.multiply(2,3);
        assertEquals(6, result);
        int result2 = calculator.multiply(0, 0);
        assertEquals(0, result2);
        int result3 = calculator.multiply(-1, -1);
        assertEquals(1, result3);
    }

    @Test
    void addPositiveNumbers() {
        assertThrows(IllegalArgumentException.class, () -> calculator.addPositiveNumbers(1, -1));
    }

}

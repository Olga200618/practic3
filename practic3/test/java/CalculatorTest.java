package test.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CalculatorTest {

    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddSuccess() throws InvalidInputException {
        double expected = 10.5;
        double actual = calculator.add(5.5, 5.0);
        assertEquals(expected, actual, "Додавання двох додатніх чисел має бути коректним.");
    }

    @Test
    void testSubtractSuccess() throws InvalidInputException {
        double expected = 7.0;
        double actual = calculator.subtract(10.0, 3.0);
        assertEquals(expected, actual, "Віднімання додатніх чисел має бути коректним.");
    }

    @Test
    void testMultiplyThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> {
            calculator.multiply(5.0, -1.0);
        }, "Множення має викликати InvalidInputException при від'ємному аргументі.");
    }
    
    @Test
    void testDivideThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> {
            calculator.divide(10.0, -2.0);
        }, "Ділення має викликати InvalidInputException при від'ємному аргументі.");
    }

    @Test
    void testDivideByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10.0, 0.0);
        }, "Ділення на нуль має викликати ArithmeticException.");
    }
}
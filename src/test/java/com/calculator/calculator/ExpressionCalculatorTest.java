package com.calculator.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для калькулятора выражений
 */
class ExpressionCalculatorTest {
    private ExpressionCalculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new ExpressionCalculator();
    }
    
    @Test
    void testBasicOperations() {
        assertEquals(7, calculator.calculate("3 + 4"), 1e-10);
        assertEquals(-1, calculator.calculate("3 - 4"), 1e-10);
        assertEquals(12, calculator.calculate("3 * 4"), 1e-10);
        assertEquals(0.75, calculator.calculate("3 / 4"), 1e-10);
        assertEquals(81, calculator.calculate("3 ^ 4"), 1e-10);
    }
    
    @Test
    void testComplexExpressions() {
        assertEquals(14, calculator.calculate("2 + 3 * 4"), 1e-10);
        assertEquals(20, calculator.calculate("(2 + 3) * 4"), 1e-10);
        assertEquals(2.5, calculator.calculate("(3 + 2) / 2"), 1e-10);
        assertEquals(10, calculator.calculate("2 + 3 * 4 - 8 / 2"), 1e-10);
    }
    
    @Test
    void testFunctions() {
        assertEquals(1, calculator.calculate("sin(pi/2)"), 1e-10);
        assertEquals(0, calculator.calculate("cos(pi/2)"), 1e-10);
        assertEquals(2, calculator.calculate("sqrt(4)"), 1e-10);
        assertEquals(8, calculator.calculate("pow(2, 3)"), 1e-10);
        assertEquals(2, calculator.calculate("log(100, 10)"), 1e-10);
        assertEquals(5, calculator.calculate("max(3, 5, 1)"), 1e-10);
        assertEquals(1, calculator.calculate("min(3, 5, 1)"), 1e-10);
    }
    
    @Test
    void testVariables() {
        calculator.setVariable("x", 5);
        calculator.setVariable("y", 3);
        assertEquals(8, calculator.calculate("x + y"), 1e-10);
        assertEquals(15, calculator.calculate("x * y"), 1e-10);
        assertEquals(17, calculator.calculate("x * y + 2"), 1e-10);
    }
    
    @Test
    void testConstants() {
        assertEquals(Math.PI, calculator.calculate("pi"), 1e-10);
        assertEquals(Math.E, calculator.calculate("e"), 1e-10);
        assertEquals(Math.PI + Math.E, calculator.calculate("pi + e"), 1e-10);
    }
    
    @Test
    void testInvalidExpressions() {
        assertThrows(RuntimeException.class, () -> calculator.calculate("3 + "));
        assertThrows(RuntimeException.class, () -> calculator.calculate("(3 + 4"));
        assertThrows(RuntimeException.class, () -> calculator.calculate("3 / 0"));
        assertThrows(RuntimeException.class, () -> calculator.calculate("unknown_func(5)"));
        assertThrows(RuntimeException.class, () -> calculator.calculate("sin(1, 2)"));
    }
    
    @Test
    void testEdgeCases() {
        assertEquals(0, calculator.calculate("0 * 100"), 1e-10);
        assertEquals(1, calculator.calculate("5 / 5"), 1e-10);
        assertEquals(-5, calculator.calculate("-5"), 1e-10);
        assertEquals(5, calculator.calculate("+5"), 1e-10);
    }
}
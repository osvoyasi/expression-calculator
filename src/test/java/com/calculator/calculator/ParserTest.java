package com.calculator.calculator;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для парсера выражений
 */
class ParserTest {
    
    @Test
    void testParserWithVariables() {
        Map<String, Double> variables = new HashMap<>();
        variables.put("x", 5.0);
        variables.put("y", 3.0);
        
        Parser parser = new Parser("x + y * 2", variables);
        assertEquals(11, parser.parse(), 1e-10);
        
        Parser parser2 = new Parser("(x + y) * 2", variables);
        assertEquals(16, parser2.parse(), 1e-10);
    }
    
    @Test
    void testParserWithFunctions() {
        Map<String, Double> variables = new HashMap<>();
        Parser parser = new Parser("sin(0) + cos(0)", variables);
        assertEquals(1, parser.parse(), 1e-10);
        
        Parser parser2 = new Parser("pow(2, 3) + sqrt(9)", variables);
        assertEquals(11, parser2.parse(), 1e-10);
    }
    
    @Test
    void testParserErrorHandling() {
        Map<String, Double> variables = new HashMap<>();
        
        // Неизвестная переменная
        Parser parser1 = new Parser("unknown_var + 5", variables);
        assertThrows(RuntimeException.class, parser1::parse);
        
        // Несбалансированные скобки
        Parser parser2 = new Parser("(3 + 4", variables);
        assertThrows(RuntimeException.class, parser2::parse);
        
        // Неизвестная функция
        Parser parser3 = new Parser("unknown_func(5)", variables);
        assertThrows(RuntimeException.class, parser3::parse);
    }
    
    @Test
    void testParserWithComplexExpressions() {
        Map<String, Double> variables = new HashMap<>();
        variables.put("a", 2.0);
        variables.put("b", 3.0);
        
        Parser parser = new Parser("a * (b + 4) - 2 ^ 3", variables);
        assertEquals(2 * (3 + 4) - 8, parser.parse(), 1e-10);
        
        Parser parser2 = new Parser("sin(a * pi) + cos(b * pi)", variables);
        assertEquals(Math.sin(2 * Math.PI) + Math.cos(3 * Math.PI), parser2.parse(), 1e-10);
    }
}
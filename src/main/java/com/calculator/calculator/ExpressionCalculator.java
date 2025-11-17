package com.calculator.calculator;

import java.util.*;

/**
 * Калькулятор математических выражений с поддержкой переменных и функций
 */
public class ExpressionCalculator {
    private final Map<String, Double> variables;
    
    /**
     * Конструктор калькулятора
     */
    public ExpressionCalculator() {
        this.variables = new HashMap<>();
        // Предопределенные константы
        variables.put("pi", Math.PI);
        variables.put("e", Math.E);
    }
    
    /**
     * Вычисляет математическое выражение
     * @param expression выражение для вычисления
     * @return результат вычисления
     * @throws RuntimeException если выражение содержит ошибки
     */
    public double calculate(String expression) {
        try {
            Parser parser = new Parser(expression, variables);
            return parser.parse();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка вычисления выражения: " + e.getMessage(), e);
        }
    }
    
    /**
     * Устанавливает значение переменной
     * @param name имя переменной
     * @param value значение переменной
     */
    public void setVariable(String name, double value) {
        variables.put(name.toLowerCase(), value);
    }
    
    /**
     * Получает значение переменной
     * @param name имя переменной
     * @return значение переменной или null если переменная не определена
     */
    public Double getVariable(String name) {
        return variables.get(name.toLowerCase());
    }
    
    /**
     * Возвращает множество имен всех переменных (исключая предопределенные константы)
     * @return множество имен пользовательских переменных
     */
    public Set<String> getUserVariables() {
        Set<String> userVars = new HashSet<>(variables.keySet());
        userVars.remove("pi");
        userVars.remove("e");
        return userVars;
    }
    
    /**
     * Очищает пользовательские переменные
     */
    public void clearUserVariables() {
        variables.keySet().removeIf(key -> !key.equals("pi") && !key.equals("e"));
    }
}
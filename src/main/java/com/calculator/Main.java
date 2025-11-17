package com.calculator;

import com.calculator.calculator.ExpressionCalculator;
import com.calculator.functions.MathFunctions;

import java.util.*;

/**
 * Главный класс приложения калькулятора
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ExpressionCalculator calculator = new ExpressionCalculator();
    
    public static void main(String[] args) {
        System.out.println("Калькулятор математических выражений");
        System.out.println("========================================");
        System.out.println("Поддерживаются операции: +, -, *, /, ^");
        System.out.println("Функции: sin, cos, tan, log, sqrt, pow, max, min");
        System.out.println("Константы: pi, e");
        System.out.println("Для выхода введите 'exit'");
        System.out.println("========================================");
        
        while (true) {
            try {
                System.out.print("\nВведите выражение: ");
                String input = scanner.nextLine().trim();
                
                if (input.equalsIgnoreCase("exit")) {
                    break;
                }
                
                if (input.isEmpty()) {
                    continue;
                }
                
                // Извлекаем переменные из выражения
                Set<String> variables = extractVariables(input);
                Set<String> existingVars = calculator.getUserVariables();
                variables.removeAll(existingVars);
                for (String var : variables) {
                    System.out.print("Введите значение для переменной '" + var + "': ");
                    String valueInput = scanner.nextLine().trim();
                    try {
                        double value = Double.parseDouble(valueInput);
                        calculator.setVariable(var, value);
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: неверный формат числа");
                        continue;
                    }
                }
                
                // Вычисляем выражение
                double result = calculator.calculate(input);
                System.out.println("Результат: " + result);
                
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        
        System.out.println("\nДо свидания!");
        scanner.close();
    }
    
    /**
     * Извлекает имена переменных из выражения
     * @param expression математическое выражение
     * @return множество имен переменных
     */
    private static Set<String> extractVariables(String expression) {
        Set<String> variables = new HashSet<>();
        StringBuilder currentVar = new StringBuilder();
        boolean inVar = false;
        
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            
            if (Character.isLetter(ch)) {
                if (!inVar) {
                    inVar = true;
                    currentVar.setLength(0);
                }
                currentVar.append(ch);
            } else {
                if (inVar) {
                    String varName = currentVar.toString();
                    if (!varName.equals("pi") && !varName.equals("e") && 
                        !com.calculator.functions.MathFunctions.hasFunction(varName)) {
                        variables.add(varName);
                    }
                    inVar = false;
                }
            }
        }
        
        // Проверяем последнюю переменную
        if (inVar) {
            String varName = currentVar.toString();
            if (!varName.equals("pi") && !varName.equals("e") && 
                !com.calculator.functions.MathFunctions.hasFunction(varName)) {
                variables.add(varName);
            }
        }
        
        return variables;
    }
}
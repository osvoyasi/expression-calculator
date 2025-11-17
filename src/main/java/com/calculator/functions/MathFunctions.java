package com.calculator.functions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Реализация математических функций
 */
public class MathFunctions {
    private static final Map<String, Function> FUNCTIONS = new HashMap<>();
    
    static {
        // Основные математические функции
        FUNCTIONS.put("sin", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return Math.sin(args.get(0));
            }
            
            @Override
            public String getName() {
                return "sin";
            }
            
            @Override
            public int getArgumentCount() {
                return 1;
            }
        });
        
        FUNCTIONS.put("cos", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return Math.cos(args.get(0));
            }
            
            @Override
            public String getName() {
                return "cos";
            }
            
            @Override
            public int getArgumentCount() {
                return 1;
            }
        });
        
        FUNCTIONS.put("tan", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return Math.tan(args.get(0));
            }
            
            @Override
            public String getName() {
                return "tan";
            }
            
            @Override
            public int getArgumentCount() {
                return 1;
            }
        });
        
        FUNCTIONS.put("log", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                if (args.size() == 1) {
                    return Math.log(args.get(0));
                } else {
                    return Math.log(args.get(1)) / Math.log(args.get(0));
                }
            }
            
            @Override
            public String getName() {
                return "log";
            }
            
            @Override
            public int getArgumentCount() {
                return -1; // Переменное количество аргументов
            }
        });
        
        FUNCTIONS.put("sqrt", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return Math.sqrt(args.get(0));
            }
            
            @Override
            public String getName() {
                return "sqrt";
            }
            
            @Override
            public int getArgumentCount() {
                return 1;
            }
        });
        
        FUNCTIONS.put("pow", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return Math.pow(args.get(0), args.get(1));
            }
            
            @Override
            public String getName() {
                return "pow";
            }
            
            @Override
            public int getArgumentCount() {
                return 2;
            }
        });
        
        FUNCTIONS.put("max", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return args.stream().mapToDouble(Double::doubleValue).max().orElse(0);
            }
            
            @Override
            public String getName() {
                return "max";
            }
            
            @Override
            public int getArgumentCount() {
                return -1;
            }
        });
        
        FUNCTIONS.put("min", new Function() {
            @Override
            public double evaluate(List<Double> args) {
                return args.stream().mapToDouble(Double::doubleValue).min().orElse(0);
            }
            
            @Override
            public String getName() {
                return "min";
            }
            
            @Override
            public int getArgumentCount() {
                return -1;
            }
        });
    }
    
    /**
     * Получает функцию по имени
     * @param name имя функции
     * @return объект функции или null если не найдена
     */
    public static Function getFunction(String name) {
        return FUNCTIONS.get(name.toLowerCase());
    }
    
    /**
     * Проверяет существование функции
     * @param name имя функции
     * @return true если функция существует
     */
    public static boolean hasFunction(String name) {
        return FUNCTIONS.containsKey(name.toLowerCase());
    }
}
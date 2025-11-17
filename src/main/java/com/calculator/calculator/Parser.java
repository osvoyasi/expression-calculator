package com.calculator.calculator;

import com.calculator.functions.MathFunctions;
import java.util.*;

/**
 * Парсер математических выражений
 */
public class Parser {
    private final List<Token> tokens;
    private int currentPos;
    private final Map<String, Double> variables;
    
    /**
     * Конструктор парсера
     * @param expression выражение для разбора
     * @param variables карта переменных
     */
    public Parser(String expression, Map<String, Double> variables) {
        this.tokens = tokenize(expression);
        this.currentPos = 0;
        this.variables = variables != null ? variables : new HashMap<>();
    }
    
    /**
     * Разбивает выражение на токены
     * @param expression входное выражение
     * @return список токенов
     */
    private List<Token> tokenize(String expression) {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        int length = expression.length();
        
        while (pos < length) {
            char ch = expression.charAt(pos);
            
            // Пропускаем пробелы
            if (Character.isWhitespace(ch)) {
                pos++;
                continue;
            }
            
            // Числа
            if (Character.isDigit(ch) || ch == '.') {
                StringBuilder number = new StringBuilder();
                while (pos < length && (Character.isDigit(expression.charAt(pos)) || 
                                       expression.charAt(pos) == '.')) {
                    number.append(expression.charAt(pos));
                    pos++;
                }
                tokens.add(new Token(TokenType.NUMBER, number.toString(), pos));
                continue;
            }
            
            // Идентификаторы и функции
            if (Character.isLetter(ch)) {
                StringBuilder identifier = new StringBuilder();
                while (pos < length && Character.isLetterOrDigit(expression.charAt(pos))) {
                    identifier.append(expression.charAt(pos));
                    pos++;
                }
                tokens.add(new Token(TokenType.IDENTIFIER, identifier.toString(), pos));
                continue;
            }
            
            // Операторы
            if (isOperator(ch)) {
                tokens.add(new Token(TokenType.OPERATOR, String.valueOf(ch), pos));
                pos++;
                continue;
            }
            
            // Скобки
            if (ch == '(') {
                tokens.add(new Token(TokenType.LEFT_PAREN, "(", pos));
                pos++;
                continue;
            }
            
            if (ch == ')') {
                tokens.add(new Token(TokenType.RIGHT_PAREN, ")", pos));
                pos++;
                continue;
            }
            
            // Запятая
            if (ch == ',') {
                tokens.add(new Token(TokenType.COMMA, ",", pos));
                pos++;
                continue;
            }
            
            throw new RuntimeException("Неизвестный символ: " + ch + " в позиции " + pos);
        }
        
        tokens.add(new Token(TokenType.EOF, "", pos));
        return tokens;
    }
    
    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }
    
    private Token getCurrentToken() {
        return tokens.get(currentPos);
    }
    
    private void advance() {
        currentPos++;
    }
    
    /**
     * Парсит и вычисляет выражение
     * @return результат вычисления
     */
    public double parse() {
        double result = parseExpression();
        if (getCurrentToken().getType() != TokenType.EOF) {
            throw new RuntimeException("Ожидается конец выражения");
        }
        return result;
    }
    
    private double parseExpression() {
        double result = parseTerm();
        
        while (getCurrentToken().getType() == TokenType.OPERATOR && 
               ("+".equals(getCurrentToken().getValue()) || "-".equals(getCurrentToken().getValue()))) {
            String operator = getCurrentToken().getValue();
            advance();
            double term = parseTerm();
            
            if ("+".equals(operator)) {
                result += term;
            } else {
                result -= term;
            }
        }
        
        return result;
    }
    
    private double parseTerm() {
        double result = parseFactor();
        
        while (getCurrentToken().getType() == TokenType.OPERATOR && 
               ("*".equals(getCurrentToken().getValue()) || "/".equals(getCurrentToken().getValue()))) {
            String operator = getCurrentToken().getValue();
            advance();
            double factor = parseFactor();
            
            if ("*".equals(operator)) {
                result *= factor;
            } else {
                if (factor == 0) {
                    throw new RuntimeException("Деление на ноль");
                }
                result /= factor;
            }
        }
        
        return result;
    }
    
    private double parseFactor() {
        double result = parsePower();
        
        while (getCurrentToken().getType() == TokenType.OPERATOR && 
               "^".equals(getCurrentToken().getValue())) {
            advance();
            double exponent = parseFactor();
            result = Math.pow(result, exponent);
        }
        
        return result;
    }
    
    private double parsePower() {
        return parsePrimary();
    }
    
    private double parsePrimary() {
        Token token = getCurrentToken();
        
        switch (token.getType()) {
            case NUMBER:
                advance();
                return Double.parseDouble(token.getValue());
                
            case IDENTIFIER:
                return parseIdentifier();
                
            case OPERATOR:
                if ("-".equals(token.getValue())) {
                    advance();
                    return -parsePrimary();
                } else if ("+".equals(token.getValue())) {
                    advance();
                    return parsePrimary();
                }
                break;
                
            case LEFT_PAREN:
                advance();
                double result = parseExpression();
                if (getCurrentToken().getType() != TokenType.RIGHT_PAREN) {
                    throw new RuntimeException("Ожидается закрывающая скобка");
                }
                advance();
                return result;
        }
        
        throw new RuntimeException("Неожиданный токен: " + token);
    }
    
    private double parseIdentifier() {
        String name = getCurrentToken().getValue();
        advance();
        
        // Проверяем, является ли идентификатор функцией
        if (getCurrentToken().getType() == TokenType.LEFT_PAREN) {
            return parseFunctionCall(name);
        } else {
            // Это переменная
            if (!variables.containsKey(name)) {
                throw new RuntimeException("Неизвестная переменная: " + name);
            }
            return variables.get(name);
        }
    }
    
    private double parseFunctionCall(String functionName) {
        if (!MathFunctions.hasFunction(functionName)) {
            throw new RuntimeException("Неизвестная функция: " + functionName);
        }
        
        advance(); // Пропускаем '('
        List<Double> arguments = new ArrayList<>();
        
        if (getCurrentToken().getType() != TokenType.RIGHT_PAREN) {
            arguments.add(parseExpression());
            
            while (getCurrentToken().getType() == TokenType.COMMA) {
                advance();
                arguments.add(parseExpression());
            }
        }
        
        if (getCurrentToken().getType() != TokenType.RIGHT_PAREN) {
            throw new RuntimeException("Ожидается закрывающая скобка для функции");
        }
        advance();
        
        com.calculator.functions.Function function = MathFunctions.getFunction(functionName);
        int expectedArgs = function.getArgumentCount();
        if (expectedArgs != -1 && arguments.size() != expectedArgs) {
            throw new RuntimeException("Функция " + functionName + " ожидает " + expectedArgs + " аргументов, получено " + arguments.size());
        }
        
        return function.evaluate(arguments);
    }
}
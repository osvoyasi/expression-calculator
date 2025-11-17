package com.calculator.calculator;

/**
 * Перечисление типов токенов для парсера выражений
 */
public enum TokenType {
    NUMBER,           // Число
    IDENTIFIER,       // Идентификатор (переменная или функция)
    OPERATOR,         // Оператор (+, -, *, /, ^)
    LEFT_PAREN,       // Левая скобка
    RIGHT_PAREN,      // Правая скобка
    COMMA,            // Запятая (для аргументов функций)
    EOF               // Конец выражения
}
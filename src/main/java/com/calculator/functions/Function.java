package com.calculator.functions;

import java.util.List;

/**
 * Интерфейс для математических функций
 */
public interface Function {
    /**
     * Вычисляет значение функции
     * @param args список аргументов
     * @return результат вычисления
     * @throws IllegalArgumentException если аргументы неверны
     */
    double evaluate(List<Double> args);
    
    /**
     * Возвращает имя функции
     * @return имя функции
     */
    String getName();
    
    /**
     * Возвращает количество ожидаемых аргументов
     * @return количество аргументов
     */
    int getArgumentCount();
}
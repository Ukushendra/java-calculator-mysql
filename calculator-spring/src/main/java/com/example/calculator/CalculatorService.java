package com.example.calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public double calculate(double num1, String operator, double num2) {
        return switch (operator) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0) {
                    throw new IllegalArgumentException("Cannot divide by zero");
                }
                yield num1 / num2;
            }
            default -> throw new IllegalArgumentException("Invalid operator");
        };
    }
}

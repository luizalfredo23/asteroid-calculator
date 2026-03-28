package com.example.asteroidcalculator.exception;

public class InvalidExpressionException extends RuntimeException {

    private final String expression;

    public InvalidExpressionException(String message) {
        this(message, null);
    }

    public InvalidExpressionException(String message, String expression) {
        super(message);
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }
}

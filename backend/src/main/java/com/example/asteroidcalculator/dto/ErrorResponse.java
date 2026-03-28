package com.example.asteroidcalculator.dto;

public record ErrorResponse(String error, String expression) {

    public static ErrorResponse of(String error) {
        return new ErrorResponse(error, null);
    }

    public static ErrorResponse of(String error, String expression) {
        return new ErrorResponse(error, expression);
    }
}

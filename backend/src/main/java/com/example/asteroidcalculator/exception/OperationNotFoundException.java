package com.example.asteroidcalculator.exception;

public class OperationNotFoundException extends RuntimeException {

    private final String id;

    public OperationNotFoundException(String id) {
        super("Operation not found");
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

package com.example.asteroidcalculator.dto;

import jakarta.validation.constraints.NotBlank;

public record CalculateRequest(@NotBlank(message = "Expression is required") String expression) {}

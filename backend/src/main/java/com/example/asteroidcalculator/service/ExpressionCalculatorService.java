package com.example.asteroidcalculator.service;

import com.example.asteroidcalculator.exception.InvalidExpressionException;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class ExpressionCalculatorService {

    private static final Pattern ALLOWED = Pattern.compile("^[0-9+\\-*/()]+$");

    /**
     * Validates and evaluates a mathematical expression containing digits, + - * / and parentheses.
     * Whitespace is stripped before validation.
     */
    public double calculate(String rawExpression) {
        if (rawExpression == null || rawExpression.isBlank()) {
            throw new InvalidExpressionException("Expression is required");
        }

        String normalized = rawExpression.replaceAll("\\s+", "");
        if (normalized.isEmpty()) {
            throw new InvalidExpressionException("Expression is empty", rawExpression.trim());
        }

        if (!ALLOWED.matcher(normalized).matches()) {
            throw new InvalidExpressionException("Invalid characters in expression", normalized);
        }

        try {
            Expression expression = new ExpressionBuilder(normalized).build();
            double result = expression.evaluate();
            if (Double.isNaN(result) || Double.isInfinite(result)) {
                throw new InvalidExpressionException("Invalid expression", normalized);
            }
            return result;
        } catch (InvalidExpressionException e) {
            throw e;
        } catch (ArithmeticException e) {
            throw new InvalidExpressionException("Invalid expression: " + e.getMessage(), normalized);
        } catch (Exception e) {
            throw new InvalidExpressionException("Invalid expression", normalized);
        }
    }

    /** Expression as sent to the evaluator (no whitespace). */
    public String normalize(String rawExpression) {
        return rawExpression == null ? "" : rawExpression.replaceAll("\\s+", "");
    }
}

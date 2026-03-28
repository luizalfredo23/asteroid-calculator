package com.example.asteroidcalculator.service;

import com.example.asteroidcalculator.domain.OperationType;
import org.springframework.stereotype.Component;

/**
 * Finds the root binary operator: at parenthesis depth 0, lowest precedence ({@code +}/{@code -} before {@code *}/{@code /});
 * ties broken by rightmost (left-associative chains).
 */
@Component
public class ExpressionRootOperatorResolver {

    public OperationType resolve(String normalized) {
        if (normalized == null || normalized.isEmpty()) {
            return null;
        }

        int depth = 0;
        int bestIndex = -1;
        int bestPrec = Integer.MAX_VALUE;

        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
            } else if (depth == 0 && isBinaryOperatorAt(normalized, i)) {
                int prec = precedence(c);
                if (bestIndex < 0 || prec < bestPrec || (prec == bestPrec && i > bestIndex)) {
                    bestPrec = prec;
                    bestIndex = i;
                }
            }
        }

        if (bestIndex < 0) {
            return null;
        }

        return switch (normalized.charAt(bestIndex)) {
            case '+' -> OperationType.SUM;
            case '-' -> OperationType.SUBTRACT;
            case '*' -> OperationType.MULTIPLY;
            case '/' -> OperationType.DIVIDE;
            default -> null;
        };
    }

    private static boolean isBinaryOperatorAt(String s, int i) {
        char c = s.charAt(i);
        if (c == '*' || c == '/') {
            return true;
        }
        if (c == '+' || c == '-') {
            return !isUnaryPlusOrMinus(s, i);
        }
        return false;
    }

    private static boolean isUnaryPlusOrMinus(String s, int i) {
        if (i == 0) {
            return true;
        }
        char p = s.charAt(i - 1);
        return p == '(' || p == '+' || p == '-' || p == '*' || p == '/';
    }

    private static int precedence(char c) {
        return (c == '+' || c == '-') ? 1 : 2;
    }
}

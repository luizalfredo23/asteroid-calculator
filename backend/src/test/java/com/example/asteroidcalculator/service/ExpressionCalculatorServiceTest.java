package com.example.asteroidcalculator.service;

import com.example.asteroidcalculator.exception.InvalidExpressionException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExpressionCalculatorServiceTest {

    private final ExpressionCalculatorService service = new ExpressionCalculatorService();

    @Test
    void evaluatesExampleFromSpec() {
        assertThat(service.calculate("1+3*(2+1)")).isEqualTo(10.0);
    }

    @Test
    void stripsWhitespace() {
        assertThat(service.calculate(" 1 + 2 ")).isEqualTo(3.0);
    }

    @Test
    void rejectsInvalidCharacters() {
        assertThatThrownBy(() -> service.calculate("1+a"))
                .isInstanceOf(InvalidExpressionException.class)
                .hasMessageContaining("Invalid characters");
    }

    @Test
    void rejectsDivisionByZero() {
        assertThatThrownBy(() -> service.calculate("1/0"))
                .isInstanceOf(InvalidExpressionException.class);
    }
}

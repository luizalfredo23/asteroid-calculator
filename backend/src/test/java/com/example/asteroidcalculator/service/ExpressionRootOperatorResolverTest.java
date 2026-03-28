package com.example.asteroidcalculator.service;

import com.example.asteroidcalculator.domain.OperationType;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExpressionRootOperatorResolverTest {

    private final ExpressionRootOperatorResolver resolver = new ExpressionRootOperatorResolver();

    @Test
    void singleNumberReturnsNull() {
        assertThat(resolver.resolve("42")).isNull();
    }

    @Test
    void additionRoot() {
        assertThat(resolver.resolve("1+2*3")).isEqualTo(OperationType.SUM);
    }

    @Test
    void multiplyBeforeAdd() {
        assertThat(resolver.resolve("1*2+3")).isEqualTo(OperationType.SUM);
    }

    @Test
    void parenthesesChangeRoot() {
        assertThat(resolver.resolve("(1+2)*3")).isEqualTo(OperationType.MULTIPLY);
    }

    @Test
    void subtract() {
        assertThat(resolver.resolve("10-2")).isEqualTo(OperationType.SUBTRACT);
    }

    @Test
    void divide() {
        assertThat(resolver.resolve("8/2")).isEqualTo(OperationType.DIVIDE);
    }

    @Test
    void leftAssociativeChain() {
        assertThat(resolver.resolve("1+2+3")).isEqualTo(OperationType.SUM);
    }

    @Test
    void unaryMinus() {
        assertThat(resolver.resolve("-5+3")).isEqualTo(OperationType.SUM);
    }

    @Test
    void specExample() {
        assertThat(resolver.resolve("1+3*(2+1)")).isEqualTo(OperationType.SUM);
    }
}

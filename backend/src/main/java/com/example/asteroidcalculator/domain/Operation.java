package com.example.asteroidcalculator.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "operations")
public class Operation {

    @Id
    @Column(length = 36)
    private String id;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant time;

    @Column(nullable = false, length = 2048)
    private String expression;

    @Column(nullable = false, precision = 30, scale = 15)
    private BigDecimal result;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private OperationType operation;

    @Column(nullable = false)
    private boolean shared;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Instant getTime() {
        return time;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public BigDecimal getResult() {
        return result;
    }

    public void setResult(BigDecimal result) {
        this.result = result;
    }

    public OperationType getOperation() {
        return operation;
    }

    public void setOperation(OperationType operation) {
        this.operation = operation;
    }

    public boolean isShared() {
        return shared;
    }

    public void setShared(boolean shared) {
        this.shared = shared;
    }
}

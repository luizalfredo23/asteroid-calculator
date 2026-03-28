package com.example.asteroidcalculator.repository;

import com.example.asteroidcalculator.domain.Operation;
import com.example.asteroidcalculator.domain.OperationType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OperationRepositoryTest {

    @Autowired
    private OperationRepository operationRepository;

    @Test
    void saveAndFind() {
        String id = UUID.randomUUID().toString();
        Operation op = new Operation();
        op.setId(id);
        op.setExpression("1+1");
        op.setResult(BigDecimal.valueOf(2));
        op.setOperation(OperationType.SUM);
        op.setShared(false);

        operationRepository.save(op);

        assertThat(operationRepository.findById(id)).isPresent();
        assertThat(operationRepository.findById(id).orElseThrow().isShared()).isFalse();
    }
}

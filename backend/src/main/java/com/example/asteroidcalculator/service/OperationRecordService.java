package com.example.asteroidcalculator.service;

import com.example.asteroidcalculator.domain.Operation;
import com.example.asteroidcalculator.domain.OperationType;
import com.example.asteroidcalculator.exception.OperationNotFoundException;
import com.example.asteroidcalculator.repository.OperationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.UUID;

@Service
public class OperationRecordService {

    private static final MathContext RESULT_CTX = MathContext.DECIMAL64;

    private final OperationRepository operationRepository;
    private final ExpressionRootOperatorResolver rootOperatorResolver;

    public OperationRecordService(
            OperationRepository operationRepository,
            ExpressionRootOperatorResolver rootOperatorResolver) {
        this.operationRepository = operationRepository;
        this.rootOperatorResolver = rootOperatorResolver;
    }

    @Transactional
    public Operation saveSuccessfulCalculation(String normalizedExpression, double result) {
        OperationType rootOp = rootOperatorResolver.resolve(normalizedExpression);
        Operation entity = new Operation();
        entity.setId(UUID.randomUUID().toString());
        entity.setExpression(normalizedExpression);
        entity.setResult(BigDecimal.valueOf(result).round(RESULT_CTX));
        entity.setOperation(rootOp);
        entity.setShared(false);
        return operationRepository.save(entity);
    }

    @Transactional
    public void markShared(String id) {
        Operation entity =
                operationRepository.findById(id).orElseThrow(() -> new OperationNotFoundException(id));
        entity.setShared(true);
        operationRepository.save(entity);
    }
}

package com.example.asteroidcalculator.controller;

import com.example.asteroidcalculator.domain.Operation;
import com.example.asteroidcalculator.dto.CalculateRequest;
import com.example.asteroidcalculator.dto.CalculateResponse;
import com.example.asteroidcalculator.service.ExpressionCalculatorService;
import com.example.asteroidcalculator.service.OperationRecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculateController {

    private final ExpressionCalculatorService calculatorService;
    private final OperationRecordService operationRecordService;

    public CalculateController(
            ExpressionCalculatorService calculatorService,
            OperationRecordService operationRecordService) {
        this.calculatorService = calculatorService;
        this.operationRecordService = operationRecordService;
    }

    @PostMapping("/calculate")
    public CalculateResponse calculate(@Valid @RequestBody CalculateRequest request) {
        double result = calculatorService.calculate(request.expression());
        String normalized = calculatorService.normalize(request.expression());
        Operation saved = operationRecordService.saveSuccessfulCalculation(normalized, result);
        return new CalculateResponse(normalized, result, saved.getId());
    }
}

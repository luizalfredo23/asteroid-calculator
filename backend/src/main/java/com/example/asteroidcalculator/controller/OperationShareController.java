package com.example.asteroidcalculator.controller;

import com.example.asteroidcalculator.service.OperationRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OperationShareController {

    private final OperationRecordService operationRecordService;

    public OperationShareController(OperationRecordService operationRecordService) {
        this.operationRecordService = operationRecordService;
    }

    @PostMapping("/operations/{id}/share")
    public ResponseEntity<Void> markShared(@PathVariable String id) {
        operationRecordService.markShared(id);
        return ResponseEntity.noContent().build();
    }
}

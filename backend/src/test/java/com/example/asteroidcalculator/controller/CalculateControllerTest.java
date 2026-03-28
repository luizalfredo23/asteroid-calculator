package com.example.asteroidcalculator.controller;

import com.example.asteroidcalculator.domain.Operation;
import com.example.asteroidcalculator.service.ExpressionCalculatorService;
import com.example.asteroidcalculator.service.OperationRecordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CalculateController.class)
class CalculateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExpressionCalculatorService calculatorService;

    @MockBean
    private OperationRecordService operationRecordService;

    @Test
    void calculateReturnsResult() throws Exception {
        when(calculatorService.calculate(anyString())).thenReturn(10.0);
        when(calculatorService.normalize(anyString())).thenReturn("1+3*(2+1)");
        Operation saved = new Operation();
        saved.setId("op-test-id");
        when(operationRecordService.saveSuccessfulCalculation(anyString(), anyDouble())).thenReturn(saved);

        mockMvc.perform(post("/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"expression\":\"1+3*(2+1)\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.expression").value("1+3*(2+1)"))
                .andExpect(jsonPath("$.result").value(10.0))
                .andExpect(jsonPath("$.id").value("op-test-id"));
    }

    @Test
    void calculateRejectsBlankExpression() throws Exception {
        mockMvc.perform(post("/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"expression\":\"\"}"))
                .andExpect(status().isBadRequest());
    }
}

package com.example.asteroidcalculator.controller;

import com.example.asteroidcalculator.exception.GlobalExceptionHandler;
import com.example.asteroidcalculator.exception.OperationNotFoundException;
import com.example.asteroidcalculator.service.OperationRecordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = OperationShareController.class)
@Import(GlobalExceptionHandler.class)
class OperationShareControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OperationRecordService operationRecordService;

    @Test
    void shareReturnsNoContent() throws Exception {
        mockMvc.perform(post("/operations/abc-123/share")).andExpect(status().isNoContent());

        verify(operationRecordService).markShared("abc-123");
    }

    @Test
    void shareUnknownIdReturns404() throws Exception {
        doThrow(new OperationNotFoundException("missing"))
                .when(operationRecordService)
                .markShared("missing");

        mockMvc.perform(post("/operations/missing/share")).andExpect(status().isNotFound());
    }
}

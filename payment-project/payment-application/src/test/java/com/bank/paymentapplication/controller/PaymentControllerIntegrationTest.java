package com.bank.paymentapplication.controller;

import com.bank.paymentservice.service.PaymentService;
import com.bank.paymentcommon.dto.PaymentRequest;
import com.bank.paymentcommon.dto.PaymentResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class PaymentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;

    @Test
    void createPayment_success() throws Exception {
        PaymentResponse response = new PaymentResponse(
            1L,
            "ACC1",
            "ACC2",
            1000.00,
            "Test",
            "PENDING"
        );

        when(paymentService.createNewPayment(any(PaymentRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/payments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"fromAccount\":\"ACC1\",\"toAccount\":\"ACC2\",\"amount\":1000.00,\"note\":\"Test\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void getPaymentById_success() throws Exception {
        PaymentResponse response = new PaymentResponse(
            1L,
            "ACC1",
            "ACC2",
            1000.00,
            "Test",
            "COMPLETED"
        );

        when(paymentService.findPaymentById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/payments/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    void getPaymentById_notFound() throws Exception {
        when(paymentService.findPaymentById(99L)).thenReturn(null);

        mockMvc.perform(get("/api/payments/99")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
package com.bank.paymentapi.controller;

import com.bank.paymentcommon.dto.PaymentRequest;
import com.bank.paymentcommon.dto.PaymentResponse;
import com.bank.paymentservice.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentControllerTest {

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private PaymentController paymentController;

    private PaymentRequest testRequest;
    private PaymentResponse testResponse;

    @BeforeEach
    void setUp() {
        testRequest = new PaymentRequest();
        testRequest.setFromAccount("ACC_001");
        testRequest.setToAccount("ACC_002");
        testRequest.setAmount(1000.00);
        testRequest.setNote("Test payment");

        testResponse = new PaymentResponse(
                1L, 
                "ACC_001", 
                "ACC_002", 
                1000.00, 
                "Test payment", 
                "PENDING"
        );
    }

    @Test
    void createPayment_success() {
        // Given
        when(paymentService.createNewPayment(any(PaymentRequest.class)))
                .thenReturn(testResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.createPayment(testRequest);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("ACC_001", response.getBody().getFromAccount());
        assertEquals("ACC_002", response.getBody().getToAccount());
        assertEquals(1000.00, response.getBody().getAmount());
        verify(paymentService, times(1)).createNewPayment(any(PaymentRequest.class));
    }

    @Test
    void createPayment_withDifferentAmounts() {
        // Given
        testRequest.setAmount(500.50);
        PaymentResponse expectedResponse = new PaymentResponse(
                2L, "ACC_001", "ACC_002", 500.50, "Half payment", "PENDING"
        );
        when(paymentService.createNewPayment(any(PaymentRequest.class)))
                .thenReturn(expectedResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.createPayment(testRequest);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(500.50, response.getBody().getAmount());
    }

    @Test
    void getAllPayments_success() {
        // Given
        PaymentResponse payment1 = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Payment 1", "PENDING"
        );
        PaymentResponse payment2 = new PaymentResponse(
                2L, "ACC_003", "ACC_004", 2000.00, "Payment 2", "COMPLETED"
        );
        List<PaymentResponse> payments = Arrays.asList(payment1, payment2);
        
        when(paymentService.getAllPayments()).thenReturn(payments);

        // When
        ResponseEntity<List<PaymentResponse>> response = paymentController.getAllPayments();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("ACC_001", response.getBody().get(0).getFromAccount());
        assertEquals("ACC_003", response.getBody().get(1).getFromAccount());
        verify(paymentService, times(1)).getAllPayments();
    }

    @Test
    void getAllPayments_emptyList() {
        // Given
        when(paymentService.getAllPayments()).thenReturn(Arrays.asList());

        // When
        ResponseEntity<List<PaymentResponse>> response = paymentController.getAllPayments();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void getPayment_success() {
        // Given
        when(paymentService.findPaymentById(1L)).thenReturn(testResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.getPayment(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("ACC_001", response.getBody().getFromAccount());
        verify(paymentService, times(1)).findPaymentById(1L);
    }

    @Test
    void getPayment_notFound() {
        // Given
        when(paymentService.findPaymentById(999L)).thenReturn(null);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.getPayment(999L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(paymentService, times(1)).findPaymentById(999L);
    }

    @Test
    void updatePayment_success() {
        // Given
        PaymentResponse updatedResponse = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1500.00, "Updated payment", "UPDATED"
        );
        when(paymentService.updatePayment(eq(1L), any(PaymentRequest.class)))
                .thenReturn(updatedResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.updatePayment(1L, testRequest);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("UPDATED", response.getBody().getStatus());
        verify(paymentService, times(1)).updatePayment(eq(1L), any(PaymentRequest.class));
    }

    @Test
    void updatePayment_notFound() {
        // Given
        when(paymentService.updatePayment(eq(999L), any(PaymentRequest.class)))
                .thenReturn(null);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.updatePayment(999L, testRequest);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(paymentService, times(1)).updatePayment(eq(999L), any(PaymentRequest.class));
    }

    @Test
    void deletePayment_success() {
        // Given
        when(paymentService.deletePayment(1L)).thenReturn(true);

        // When
        ResponseEntity<String> response = paymentController.deletePayment(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Payment deleted successfully", response.getBody());
        verify(paymentService, times(1)).deletePayment(1L);
    }

    @Test
    void deletePayment_notFound() {
        // Given
        when(paymentService.deletePayment(999L)).thenReturn(false);

        // When
        ResponseEntity<String> response = paymentController.deletePayment(999L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertTrue(response.getBody().contains("Payment not found with ID: 999"));
        verify(paymentService, times(1)).deletePayment(999L);
    }

    @Test
    void createPayment_withNullNote() {
        // Given
        testRequest.setNote(null);
        PaymentResponse responseWithNullNote = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, null, "PENDING"
        );
        when(paymentService.createNewPayment(any(PaymentRequest.class)))
                .thenReturn(responseWithNullNote);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.createPayment(testRequest);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNull(response.getBody().getNote());
    }

    @Test
    void createPayment_withZeroAmount() {
        // Given
        testRequest.setAmount(0.0);
        PaymentResponse zeroAmountResponse = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 0.0, "Zero payment", "PENDING"
        );
        when(paymentService.createNewPayment(any(PaymentRequest.class)))
                .thenReturn(zeroAmountResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.createPayment(testRequest);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(0.0, response.getBody().getAmount());
    }

    @Test
    void createPayment_withLargeAmount() {
        // Given
        testRequest.setAmount(999999999.99);
        PaymentResponse largeAmountResponse = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 999999999.99, "Large payment", "PENDING"
        );
        when(paymentService.createNewPayment(any(PaymentRequest.class)))
                .thenReturn(largeAmountResponse);

        // When
        ResponseEntity<PaymentResponse> response = paymentController.createPayment(testRequest);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(999999999.99, response.getBody().getAmount());
    }
}
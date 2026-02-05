package com.bank.paymentservice.service;

import com.bank.paymentcommon.dto.PaymentRequest;
import com.bank.paymentcommon.dto.PaymentResponse;
import com.bank.paymentpersistence.entity.PaymentEntity;
import com.bank.paymentpersistence.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    private PaymentEntity testPayment;
    private PaymentRequest testRequest;

    @BeforeEach
    void setUp() {
        testPayment = new PaymentEntity();
        testPayment.setId(1L);
        testPayment.setFromAccount("ACC_001");
        testPayment.setToAccount("ACC_002");
        testPayment.setAmount(1000.00);
        testPayment.setStatus("PENDING");
        testPayment.setNote("Test payment");

        testRequest = new PaymentRequest();
        testRequest.setFromAccount("ACC_001");
        testRequest.setToAccount("ACC_002");
        testRequest.setAmount(1000.00);
        testRequest.setNote("Test payment");
    }

    @Test
    void createNewPayment_success() {
        // Given
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        PaymentResponse response = paymentService.createNewPayment(testRequest);

        // Then
        assertNotNull(response);
        assertEquals("ACC_001", response.getFromAccount());
        assertEquals(1000.00, response.getAmount());
        verify(paymentRepository, times(1)).save(any(PaymentEntity.class));
    }

    @Test
    void createNewPayment_verifiesEntityFields() {
        // Given
        ArgumentCaptor<PaymentEntity> captor = ArgumentCaptor.forClass(PaymentEntity.class);
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        paymentService.createNewPayment(testRequest);

        // Then
        verify(paymentRepository).save(captor.capture());
        PaymentEntity captured = captor.getValue();
        assertEquals("ACC_001", captured.getFromAccount());
        assertEquals("ACC_002", captured.getToAccount());
        assertEquals(1000.00, captured.getAmount());
        assertEquals("Test payment", captured.getNote());
        assertEquals("PENDING", captured.getStatus());
    }

    @Test
    void createNewPayment_nullRequest_throwsException() {
        // When & Then
        assertThrows(NullPointerException.class, () -> paymentService.createNewPayment(null));
    }

    @Test
    void createNewPayment_withZeroAmount() {
        // Given
        testRequest.setAmount(0.0);
        testPayment.setAmount(0.0);
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        PaymentResponse response = paymentService.createNewPayment(testRequest);

        // Then
        assertEquals(0.0, response.getAmount());
    }

    @Test
    void createNewPayment_withNullNote() {
        // Given
        testRequest.setNote(null);
        testPayment.setNote(null);
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        PaymentResponse response = paymentService.createNewPayment(testRequest);

        // Then
        assertNull(response.getNote());
    }

    @Test
    void getAllPayments_success() {
        // Given
        PaymentEntity payment1 = new PaymentEntity("ACC_001", "ACC_002", 1000.00, "Payment 1", "PENDING");
        payment1.setId(1L);
        PaymentEntity payment2 = new PaymentEntity("ACC_003", "ACC_004", 2000.00, "Payment 2", "COMPLETED");
        payment2.setId(2L);
        
        when(paymentRepository.findAll()).thenReturn(Arrays.asList(payment1, payment2));

        // When
        List<PaymentResponse> responses = paymentService.getAllPayments();

        // Then
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("ACC_001", responses.get(0).getFromAccount());
        assertEquals("ACC_003", responses.get(1).getFromAccount());
        verify(paymentRepository, times(1)).findAll();
    }

    @Test
    void getAllPayments_emptyList() {
        // Given
        when(paymentRepository.findAll()).thenReturn(new ArrayList<>());

        // When
        List<PaymentResponse> responses = paymentService.getAllPayments();

        // Then
        assertNotNull(responses);
        assertTrue(responses.isEmpty());
        verify(paymentRepository, times(1)).findAll();
    }

    @Test
    void getAllPayments_singlePayment() {
        // Given
        when(paymentRepository.findAll()).thenReturn(Arrays.asList(testPayment));

        // When
        List<PaymentResponse> responses = paymentService.getAllPayments();

        // Then
        assertEquals(1, responses.size());
        assertEquals(1L, responses.get(0).getId());
    }

    @Test
    void findPaymentById_success() {
        // Given
        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(testPayment));

        // When
        PaymentResponse response = paymentService.findPaymentById(1L);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("ACC_001", response.getFromAccount());
        verify(paymentRepository, times(1)).findById(1L);
    }

    @Test
    void findPaymentById_notFound() {
        // Given
        when(paymentRepository.findById(999L))
            .thenReturn(Optional.empty());

        // When
        PaymentResponse response = paymentService.findPaymentById(999L);

        // Then
        assertNull(response);
        verify(paymentRepository, times(1)).findById(999L);
    }

    @Test
    void findPaymentById_nullId_returnsNull() {
        // When
        PaymentResponse response = paymentService.findPaymentById(null);

        // Then
        assertNull(response);
    }

    @Test
    void findPaymentById_verifyResponseMapping() {
        // Given
        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(testPayment));

        // When
        PaymentResponse response = paymentService.findPaymentById(1L);

        // Then
        assertEquals(testPayment.getId(), response.getId());
        assertEquals(testPayment.getFromAccount(), response.getFromAccount());
        assertEquals(testPayment.getToAccount(), response.getToAccount());
        assertEquals(testPayment.getAmount(), response.getAmount());
        assertEquals(testPayment.getNote(), response.getNote());
        assertEquals(testPayment.getStatus(), response.getStatus());
    }

    @Test
    void updatePayment_success() {
        // Given
        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(testPayment));
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        PaymentResponse response = paymentService.updatePayment(1L, testRequest);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(paymentRepository, times(1)).findById(1L);
        verify(paymentRepository, times(1)).save(any(PaymentEntity.class));
    }

    @Test
    void updatePayment_notFound() {
        // Given
        when(paymentRepository.findById(999L))
            .thenReturn(Optional.empty());

        // When
        PaymentResponse response = paymentService.updatePayment(999L, testRequest);

        // Then
        assertNull(response);
        verify(paymentRepository, times(1)).findById(999L);
        verify(paymentRepository, never()).save(any(PaymentEntity.class));
    }

    @Test
    void updatePayment_updatesAllFields() {
        // Given
        PaymentRequest updateRequest = new PaymentRequest();
        updateRequest.setFromAccount("ACC_NEW_001");
        updateRequest.setToAccount("ACC_NEW_002");
        updateRequest.setAmount(5000.00);
        updateRequest.setNote("Updated note");

        ArgumentCaptor<PaymentEntity> captor = ArgumentCaptor.forClass(PaymentEntity.class);
        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(testPayment));
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(testPayment);

        // When
        paymentService.updatePayment(1L, updateRequest);

        // Then
        verify(paymentRepository).save(captor.capture());
        PaymentEntity captured = captor.getValue();
        assertEquals("ACC_NEW_001", captured.getFromAccount());
        assertEquals("ACC_NEW_002", captured.getToAccount());
        assertEquals(5000.00, captured.getAmount());
        assertEquals("Updated note", captured.getNote());
        assertEquals("UPDATED", captured.getStatus());
    }

    @Test
    void updatePayment_setsStatusToUpdated() {
        // Given
        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(testPayment));
        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        PaymentResponse response = paymentService.updatePayment(1L, testRequest);

        // Then
        assertEquals("UPDATED", response.getStatus());
    }

    @Test
    void deletePayment_success() {
        // Given
        when(paymentRepository.existsById(1L))
            .thenReturn(true);
        doNothing().when(paymentRepository).deleteById(1L);

        // When
        boolean result = paymentService.deletePayment(1L);

        // Then
        assertTrue(result);
        verify(paymentRepository, times(1)).existsById(1L);
        verify(paymentRepository, times(1)).deleteById(1L);
    }

    @Test
    void deletePayment_notFound() {
        // Given
        when(paymentRepository.existsById(999L))
            .thenReturn(false);

        // When
        boolean result = paymentService.deletePayment(999L);

        // Then
        assertFalse(result);
        verify(paymentRepository, times(1)).existsById(999L);
        verify(paymentRepository, never()).deleteById(999L);
    }

    @Test
    void deletePayment_nullId() {
        // Given
        when(paymentRepository.existsById(null))
            .thenReturn(false);

        // When
        boolean result = paymentService.deletePayment(null);

        // Then
        assertFalse(result);
    }

    @Test
    void deletePayment_verifyDeletionOrder() {
        // Given
        when(paymentRepository.existsById(1L))
            .thenReturn(true);

        // When
        paymentService.deletePayment(1L);

        // Then - verify existsById is called before deleteById
        var inOrder = inOrder(paymentRepository);
        inOrder.verify(paymentRepository).existsById(1L);
        inOrder.verify(paymentRepository).deleteById(1L);
    }
}
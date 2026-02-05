package com.bank.paymentpersistence.repository;

import com.bank.paymentpersistence.entity.PaymentEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentRepositoryTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Test
    void testSavePayment() {
        // Given
        PaymentEntity payment = new PaymentEntity();
        payment.setId(1L);
        payment.setFromAccount("ACC_001");
        payment.setToAccount("ACC_002");
        payment.setAmount(1000.00); // Changed to double
        payment.setStatus("PENDING");

        when(paymentRepository.save(any(PaymentEntity.class)))
            .thenReturn(payment);

        // When
        PaymentEntity saved = paymentRepository.save(payment);

        // Then
        assertNotNull(saved.getId());
        assertEquals("ACC_001", saved.getFromAccount());
        assertEquals(1000.00, saved.getAmount()); // Changed to double
        verify(paymentRepository, times(1)).save(any(PaymentEntity.class));
    }

    @Test
    void testFindById() {
        // Given
        PaymentEntity payment = new PaymentEntity();
        payment.setId(1L);
        payment.setFromAccount("ACC_001");

        when(paymentRepository.findById(1L))
            .thenReturn(Optional.of(payment));

        // When
        Optional<PaymentEntity> found = paymentRepository.findById(1L);

        // Then
        assertTrue(found.isPresent());
        assertEquals("ACC_001", found.get().getFromAccount());
        verify(paymentRepository, times(1)).findById(1L);
    }
}

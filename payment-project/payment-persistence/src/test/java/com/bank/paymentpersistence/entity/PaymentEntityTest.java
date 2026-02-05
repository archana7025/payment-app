package com.bank.paymentpersistence.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentEntityTest {

    @Test
    void testNoArgsConstructor() {
        // When
        PaymentEntity entity = new PaymentEntity();

        // Then
        assertNotNull(entity);
        assertNull(entity.getId());
        assertNull(entity.getFromAccount());
        assertNull(entity.getToAccount());
        assertEquals(0.0, entity.getAmount());
        assertNull(entity.getNote());
        assertNull(entity.getStatus());
    }

    @Test
    void testAllArgsConstructor() {
        // When
        PaymentEntity entity = new PaymentEntity(
                "ACC_001", "ACC_002", 1000.00, "Test payment", "PENDING"
        );

        // Then
        assertNotNull(entity);
        assertNull(entity.getId()); // ID is auto-generated, so it's null initially
        assertEquals("ACC_001", entity.getFromAccount());
        assertEquals("ACC_002", entity.getToAccount());
        assertEquals(1000.00, entity.getAmount());
        assertEquals("Test payment", entity.getNote());
        assertEquals("PENDING", entity.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setId(1L);
        entity.setFromAccount("ACC_123");
        entity.setToAccount("ACC_456");
        entity.setAmount(2500.50);
        entity.setNote("Monthly payment");
        entity.setStatus("COMPLETED");

        // Then
        assertEquals(1L, entity.getId());
        assertEquals("ACC_123", entity.getFromAccount());
        assertEquals("ACC_456", entity.getToAccount());
        assertEquals(2500.50, entity.getAmount());
        assertEquals("Monthly payment", entity.getNote());
        assertEquals("COMPLETED", entity.getStatus());
    }

    @Test
    void testSetId() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setId(100L);

        // Then
        assertEquals(100L, entity.getId());
    }

    @Test
    void testSetFromAccount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setFromAccount("SAVINGS_001");

        // Then
        assertEquals("SAVINGS_001", entity.getFromAccount());
    }

    @Test
    void testSetToAccount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setToAccount("CHECKING_002");

        // Then
        assertEquals("CHECKING_002", entity.getToAccount());
    }

    @Test
    void testSetAmount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setAmount(999.99);

        // Then
        assertEquals(999.99, entity.getAmount());
    }

    @Test
    void testSetNote() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setNote("Utility bill payment");

        // Then
        assertEquals("Utility bill payment", entity.getNote());
    }

    @Test
    void testSetStatus() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setStatus("FAILED");

        // Then
        assertEquals("FAILED", entity.getStatus());
    }

    @Test
    void testNullValues() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setFromAccount(null);
        entity.setToAccount(null);
        entity.setNote(null);
        entity.setStatus(null);

        // Then
        assertNull(entity.getFromAccount());
        assertNull(entity.getToAccount());
        assertNull(entity.getNote());
        assertNull(entity.getStatus());
    }

    @Test
    void testZeroAmount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setAmount(0.0);

        // Then
        assertEquals(0.0, entity.getAmount());
    }

    @Test
    void testNegativeAmount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setAmount(-100.00);

        // Then
        assertEquals(-100.00, entity.getAmount());
    }

    @Test
    void testLargeAmount() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setAmount(999999999.99);

        // Then
        assertEquals(999999999.99, entity.getAmount());
    }

    @Test
    void testEmptyStrings() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When
        entity.setFromAccount("");
        entity.setToAccount("");
        entity.setNote("");
        entity.setStatus("");

        // Then
        assertEquals("", entity.getFromAccount());
        assertEquals("", entity.getToAccount());
        assertEquals("", entity.getNote());
        assertEquals("", entity.getStatus());
    }

    @Test
    void testMultipleSettersOnSameEntity() {
        // Given
        PaymentEntity entity = new PaymentEntity();

        // When - Set values multiple times
        entity.setFromAccount("ACC_001");
        entity.setFromAccount("ACC_002");
        entity.setAmount(100.00);
        entity.setAmount(200.00);

        // Then - Should keep the last value
        assertEquals("ACC_002", entity.getFromAccount());
        assertEquals(200.00, entity.getAmount());
    }

    @Test
    void testConstructorWithNullValues() {
        // When
        PaymentEntity entity = new PaymentEntity(null, null, 0.0, null, null);

        // Then
        assertNull(entity.getFromAccount());
        assertNull(entity.getToAccount());
        assertEquals(0.0, entity.getAmount());
        assertNull(entity.getNote());
        assertNull(entity.getStatus());
    }

    @Test
    void testConstructorWithEmptyStrings() {
        // When
        PaymentEntity entity = new PaymentEntity("", "", 0.0, "", "");

        // Then
        assertEquals("", entity.getFromAccount());
        assertEquals("", entity.getToAccount());
        assertEquals("", entity.getNote());
        assertEquals("", entity.getStatus());
    }

    @Test
    void testConstructorFollowedBySetters() {
        // When
        PaymentEntity entity = new PaymentEntity(
                "ACC_001", "ACC_002", 500.00, "Initial", "PENDING"
        );
        
        entity.setId(5L);
        entity.setAmount(750.00);
        entity.setStatus("UPDATED");

        // Then
        assertEquals(5L, entity.getId());
        assertEquals("ACC_001", entity.getFromAccount());
        assertEquals("ACC_002", entity.getToAccount());
        assertEquals(750.00, entity.getAmount());
        assertEquals("Initial", entity.getNote());
        assertEquals("UPDATED", entity.getStatus());
    }
}
package com.bank.paymentcommon.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentResponseTest {

    @Test
    void testConstructorAndGetters() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Test payment", "PENDING"
        );

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("ACC_001", response.getFromAccount());
        assertEquals("ACC_002", response.getToAccount());
        assertEquals(1000.00, response.getAmount());
        assertEquals("Test payment", response.getNote());
        assertEquals("PENDING", response.getStatus());
    }

    @Test
    void testConstructorWithNullId() {
        // When
        PaymentResponse response = new PaymentResponse(
                null, "ACC_001", "ACC_002", 1000.00, "Test payment", "PENDING"
        );

        // Then
        assertNull(response.getId());
    }

    @Test
    void testConstructorWithNullFromAccount() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, null, "ACC_002", 1000.00, "Test payment", "PENDING"
        );

        // Then
        assertNull(response.getFromAccount());
    }

    @Test
    void testConstructorWithNullToAccount() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", null, 1000.00, "Test payment", "PENDING"
        );

        // Then
        assertNull(response.getToAccount());
    }

    @Test
    void testConstructorWithZeroAmount() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 0.0, "Test payment", "PENDING"
        );

        // Then
        assertEquals(0.0, response.getAmount());
    }

    @Test
    void testConstructorWithNullNote() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, null, "PENDING"
        );

        // Then
        assertNull(response.getNote());
    }

    @Test
    void testConstructorWithNullStatus() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Test payment", null
        );

        // Then
        assertNull(response.getStatus());
    }

    @Test
    void testConstructorWithEmptyStrings() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "", "", 0.0, "", ""
        );

        // Then
        assertEquals("", response.getFromAccount());
        assertEquals("", response.getToAccount());
        assertEquals("", response.getNote());
        assertEquals("", response.getStatus());
    }

    @Test
    void testConstructorWithLargeAmount() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 999999999.99, "Large payment", "PENDING"
        );

        // Then
        assertEquals(999999999.99, response.getAmount());
    }

    @Test
    void testConstructorWithNegativeAmount() {
        // When
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", -500.00, "Refund", "COMPLETED"
        );

        // Then
        assertEquals(-500.00, response.getAmount());
    }

    @Test
    void testGetId() {
        // Given
        PaymentResponse response = new PaymentResponse(
                100L, "ACC_001", "ACC_002", 1000.00, "Test", "PENDING"
        );

        // When
        Long id = response.getId();

        // Then
        assertEquals(100L, id);
    }

    @Test
    void testGetFromAccount() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "SAVINGS_123", "ACC_002", 1000.00, "Test", "PENDING"
        );

        // When
        String fromAccount = response.getFromAccount();

        // Then
        assertEquals("SAVINGS_123", fromAccount);
    }

    @Test
    void testGetToAccount() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "CHECKING_456", 1000.00, "Test", "PENDING"
        );

        // When
        String toAccount = response.getToAccount();

        // Then
        assertEquals("CHECKING_456", toAccount);
    }

    @Test
    void testGetAmount() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 2500.75, "Test", "PENDING"
        );

        // When
        double amount = response.getAmount();

        // Then
        assertEquals(2500.75, amount);
    }

    @Test
    void testGetNote() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Monthly payment", "PENDING"
        );

        // When
        String note = response.getNote();

        // Then
        assertEquals("Monthly payment", note);
    }

    @Test
    void testGetStatus() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Test", "COMPLETED"
        );

        // When
        String status = response.getStatus();

        // Then
        assertEquals("COMPLETED", status);
    }

    @Test
    void testDifferentStatuses() {
        // Test PENDING status
        PaymentResponse pending = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Test", "PENDING"
        );
        assertEquals("PENDING", pending.getStatus());

        // Test COMPLETED status
        PaymentResponse completed = new PaymentResponse(
                2L, "ACC_001", "ACC_002", 1000.00, "Test", "COMPLETED"
        );
        assertEquals("COMPLETED", completed.getStatus());

        // Test UPDATED status
        PaymentResponse updated = new PaymentResponse(
                3L, "ACC_001", "ACC_002", 1000.00, "Test", "UPDATED"
        );
        assertEquals("UPDATED", updated.getStatus());

        // Test FAILED status
        PaymentResponse failed = new PaymentResponse(
                4L, "ACC_001", "ACC_002", 1000.00, "Test", "FAILED"
        );
        assertEquals("FAILED", failed.getStatus());
    }

    @Test
    void testLongNote() {
        // Given
        String longNote = "This is a very long note that contains a lot of information about the payment transaction and its purpose. ".repeat(10);
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, longNote, "PENDING"
        );

        // When
        String note = response.getNote();

        // Then
        assertEquals(longNote, note);
    }

    @Test
    void testSpecialCharacters() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC@123", "ACC#456", 1000.00, "Payment !@#$%", "PENDING"
        );

        // Then
        assertEquals("ACC@123", response.getFromAccount());
        assertEquals("ACC#456", response.getToAccount());
        assertEquals("Payment !@#$%", response.getNote());
    }

    @Test
    void testDecimalPrecision() {
        // Given
        PaymentResponse response = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 123.456789, "Test", "PENDING"
        );

        // When
        double amount = response.getAmount();

        // Then
        assertEquals(123.456789, amount);
    }

    @Test
    void testMultipleInstances() {
        // Given
        PaymentResponse response1 = new PaymentResponse(
                1L, "ACC_001", "ACC_002", 1000.00, "Payment 1", "PENDING"
        );
        PaymentResponse response2 = new PaymentResponse(
                2L, "ACC_003", "ACC_004", 2000.00, "Payment 2", "COMPLETED"
        );

        // Then - Verify they are independent
        assertNotEquals(response1.getId(), response2.getId());
        assertNotEquals(response1.getFromAccount(), response2.getFromAccount());
        assertNotEquals(response1.getAmount(), response2.getAmount());
    }
}
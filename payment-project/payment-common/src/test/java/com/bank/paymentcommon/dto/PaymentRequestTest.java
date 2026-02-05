package com.bank.paymentcommon.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentRequestTest {

    @Test
    void testDefaultConstructor() {
        // When
        PaymentRequest request = new PaymentRequest();

        // Then
        assertNotNull(request);
        assertNull(request.getFromAccount());
        assertNull(request.getToAccount());
        assertEquals(0.0, request.getAmount());
        assertNull(request.getNote());
    }

    @Test
    void testSetAndGetFromAccount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setFromAccount("ACC_001");

        // Then
        assertEquals("ACC_001", request.getFromAccount());
    }

    @Test
    void testSetAndGetToAccount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setToAccount("ACC_002");

        // Then
        assertEquals("ACC_002", request.getToAccount());
    }

    @Test
    void testSetAndGetAmount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setAmount(1500.75);

        // Then
        assertEquals(1500.75, request.getAmount());
    }

    @Test
    void testSetAndGetNote() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setNote("Payment for invoice");

        // Then
        assertEquals("Payment for invoice", request.getNote());
    }

    @Test
    void testSetAllFields() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setFromAccount("SAVINGS_001");
        request.setToAccount("CHECKING_002");
        request.setAmount(2500.00);
        request.setNote("Monthly transfer");

        // Then
        assertEquals("SAVINGS_001", request.getFromAccount());
        assertEquals("CHECKING_002", request.getToAccount());
        assertEquals(2500.00, request.getAmount());
        assertEquals("Monthly transfer", request.getNote());
    }

    @Test
    void testNullValues() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setFromAccount(null);
        request.setToAccount(null);
        request.setNote(null);

        // Then
        assertNull(request.getFromAccount());
        assertNull(request.getToAccount());
        assertNull(request.getNote());
    }

    @Test
    void testEmptyStrings() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setFromAccount("");
        request.setToAccount("");
        request.setNote("");

        // Then
        assertEquals("", request.getFromAccount());
        assertEquals("", request.getToAccount());
        assertEquals("", request.getNote());
    }

    @Test
    void testZeroAmount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setAmount(0.0);

        // Then
        assertEquals(0.0, request.getAmount());
    }

    @Test
    void testNegativeAmount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setAmount(-500.00);

        // Then
        assertEquals(-500.00, request.getAmount());
    }

    @Test
    void testLargeAmount() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setAmount(999999999.99);

        // Then
        assertEquals(999999999.99, request.getAmount());
    }

    @Test
    void testMultipleSetters() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When - Set values multiple times
        request.setFromAccount("ACC_001");
        request.setFromAccount("ACC_002");
        request.setAmount(100.00);
        request.setAmount(200.00);

        // Then - Should keep the last value
        assertEquals("ACC_002", request.getFromAccount());
        assertEquals(200.00, request.getAmount());
    }

    @Test
    void testLongAccountNumbers() {
        // Given
        PaymentRequest request = new PaymentRequest();
        String longAccountNumber = "ACC_" + "1".repeat(100);

        // When
        request.setFromAccount(longAccountNumber);
        request.setToAccount(longAccountNumber);

        // Then
        assertEquals(longAccountNumber, request.getFromAccount());
        assertEquals(longAccountNumber, request.getToAccount());
    }

    @Test
    void testSpecialCharactersInNote() {
        // Given
        PaymentRequest request = new PaymentRequest();
        String specialNote = "Payment @#$%^&*() with special chars!";

        // When
        request.setNote(specialNote);

        // Then
        assertEquals(specialNote, request.getNote());
    }

    @Test
    void testDecimalPrecision() {
        // Given
        PaymentRequest request = new PaymentRequest();

        // When
        request.setAmount(123.456789);

        // Then
        assertEquals(123.456789, request.getAmount());
    }
}
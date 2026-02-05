package com.bank.paymentcommon.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    @Test
    void testDefaultConstructor() {
        // When
        LoginRequest request = new LoginRequest();

        // Then
        assertNotNull(request);
        assertNull(request.getUsername());
        assertNull(request.getPassword());
    }

    @Test
    void testSetAndGetUsername() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername("testuser");

        // Then
        assertEquals("testuser", request.getUsername());
    }

    @Test
    void testSetAndGetPassword() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setPassword("testpass123");

        // Then
        assertEquals("testpass123", request.getPassword());
    }

    @Test
    void testSetBothFields() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername("admin");
        request.setPassword("admin123");

        // Then
        assertEquals("admin", request.getUsername());
        assertEquals("admin123", request.getPassword());
    }

    @Test
    void testNullUsername() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername(null);

        // Then
        assertNull(request.getUsername());
    }

    @Test
    void testNullPassword() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setPassword(null);

        // Then
        assertNull(request.getPassword());
    }

    @Test
    void testEmptyUsername() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername("");

        // Then
        assertEquals("", request.getUsername());
    }

    @Test
    void testEmptyPassword() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setPassword("");

        // Then
        assertEquals("", request.getPassword());
    }

    @Test
    void testLongUsername() {
        // Given
        LoginRequest request = new LoginRequest();
        String longUsername = "user_" + "a".repeat(100);

        // When
        request.setUsername(longUsername);

        // Then
        assertEquals(longUsername, request.getUsername());
    }

    @Test
    void testLongPassword() {
        // Given
        LoginRequest request = new LoginRequest();
        String longPassword = "pass_" + "b".repeat(100);

        // When
        request.setPassword(longPassword);

        // Then
        assertEquals(longPassword, request.getPassword());
    }

    @Test
    void testSpecialCharactersInUsername() {
        // Given
        LoginRequest request = new LoginRequest();
        String specialUsername = "user@domain.com";

        // When
        request.setUsername(specialUsername);

        // Then
        assertEquals(specialUsername, request.getUsername());
    }

    @Test
    void testSpecialCharactersInPassword() {
        // Given
        LoginRequest request = new LoginRequest();
        String specialPassword = "P@ssw0rd!#$%";

        // When
        request.setPassword(specialPassword);

        // Then
        assertEquals(specialPassword, request.getPassword());
    }

    @Test
    void testMultipleSetters() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername("user1");
        request.setUsername("user2");
        request.setPassword("pass1");
        request.setPassword("pass2");

        // Then
        assertEquals("user2", request.getUsername());
        assertEquals("pass2", request.getPassword());
    }

    @Test
    void testWhitespaceInUsername() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername(" user name ");

        // Then
        assertEquals(" user name ", request.getUsername());
    }

    @Test
    void testWhitespaceInPassword() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setPassword(" pass word ");

        // Then
        assertEquals(" pass word ", request.getPassword());
    }

    @Test
    void testNumericUsername() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setUsername("12345");

        // Then
        assertEquals("12345", request.getUsername());
    }

    @Test
    void testNumericPassword() {
        // Given
        LoginRequest request = new LoginRequest();

        // When
        request.setPassword("98765");

        // Then
        assertEquals("98765", request.getPassword());
    }
}
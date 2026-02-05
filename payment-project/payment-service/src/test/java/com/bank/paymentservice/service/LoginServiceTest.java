package com.bank.paymentservice.service;

import com.bank.paymentcommon.dto.LoginRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @InjectMocks
    private LoginService loginService;

    private LoginRequest loginRequest;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
    }

    @Test
    void checkLogin_withCorrectCredentials_returnsTrue() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertTrue(result);
    }

    @Test
    void checkLogin_withIncorrectUsername_returnsFalse() {
        // Given
        loginRequest.setUsername("wronguser");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withIncorrectPassword_returnsFalse() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword("wrongpassword");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withBothIncorrect_returnsFalse() {
        // Given
        loginRequest.setUsername("wronguser");
        loginRequest.setPassword("wrongpassword");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withNullUsername_returnsFalse() {
        // Given
        loginRequest.setUsername(null);
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withNullPassword_returnsFalse() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword(null);

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withBothNull_returnsFalse() {
        // Given
        loginRequest.setUsername(null);
        loginRequest.setPassword(null);

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withEmptyUsername_returnsFalse() {
        // Given
        loginRequest.setUsername("");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withEmptyPassword_returnsFalse() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword("");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withCaseSensitiveUsername_returnsFalse() {
        // Given
        loginRequest.setUsername("User");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withWhitespaceInUsername_returnsFalse() {
        // Given
        loginRequest.setUsername(" user ");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withWhitespaceInPassword_returnsFalse() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword(" 1234 ");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_multipleTimes_returnsConsistentResults() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword("1234");

        // When
        boolean result1 = loginService.checkLogin(loginRequest);
        boolean result2 = loginService.checkLogin(loginRequest);
        boolean result3 = loginService.checkLogin(loginRequest);

        // Then
        assertTrue(result1);
        assertTrue(result2);
        assertTrue(result3);
    }

    @Test
    void checkLogin_withSimilarUsername_returnsFalse() {
        // Given
        loginRequest.setUsername("user1");
        loginRequest.setPassword("1234");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }

    @Test
    void checkLogin_withSimilarPassword_returnsFalse() {
        // Given
        loginRequest.setUsername("user");
        loginRequest.setPassword("12345");

        // When
        boolean result = loginService.checkLogin(loginRequest);

        // Then
        assertFalse(result);
    }
}
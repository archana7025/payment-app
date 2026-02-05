package com.bank.paymentapi.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TestControllerTest {

    @InjectMocks
    private TestController testController;

    @Test
    void test_returnsSuccessMessage() {
        // When
        ResponseEntity<?> response = testController.test();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void test_returnsMapWithMessage() {
        // When
        ResponseEntity<?> response = testController.test();

        // Then
        assertTrue(response.getBody() instanceof Map);
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertTrue(body.containsKey("message"));
        assertEquals("API is working!", body.get("message"));
    }

    @Test
    void test_returnsMapWithTimestamp() {
        // When
        ResponseEntity<?> response = testController.test();

        // Then
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertTrue(body.containsKey("timestamp"));
        assertNotNull(body.get("timestamp"));
        assertTrue(body.get("timestamp") instanceof Long);
    }

    @Test
    void test_timestampIsRecent() {
        // Given
        long beforeCall = System.currentTimeMillis();

        // When
        ResponseEntity<?> response = testController.test();

        // Then
        long afterCall = System.currentTimeMillis();
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        long timestamp = (Long) body.get("timestamp");
        
        assertTrue(timestamp >= beforeCall);
        assertTrue(timestamp <= afterCall);
    }

    @Test
    void protectedEndpoint_returnsSuccessMessage() {
        // When
        ResponseEntity<?> response = testController.protectedEndpoint();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void protectedEndpoint_returnsMapWithMessage() {
        // When
        ResponseEntity<?> response = testController.protectedEndpoint();

        // Then
        assertTrue(response.getBody() instanceof Map);
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertTrue(body.containsKey("message"));
        assertEquals("You accessed a protected endpoint!", body.get("message"));
    }

    @Test
    void protectedEndpoint_returnsMapWithTimestamp() {
        // When
        ResponseEntity<?> response = testController.protectedEndpoint();

        // Then
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertTrue(body.containsKey("timestamp"));
        assertNotNull(body.get("timestamp"));
        assertTrue(body.get("timestamp") instanceof Long);
    }

    @Test
    void protectedEndpoint_timestampIsRecent() {
        // Given
        long beforeCall = System.currentTimeMillis();

        // When
        ResponseEntity<?> response = testController.protectedEndpoint();

        // Then
        long afterCall = System.currentTimeMillis();
        @SuppressWarnings("unchecked")
        Map<String, Object> body = (Map<String, Object>) response.getBody();
        long timestamp = (Long) body.get("timestamp");
        
        assertTrue(timestamp >= beforeCall);
        assertTrue(timestamp <= afterCall);
    }

    @Test
    void test_returnsDifferentTimestampsOnMultipleCalls() throws InterruptedException {
        // When
        ResponseEntity<?> response1 = testController.test();
        Thread.sleep(10); // Small delay to ensure different timestamps
        ResponseEntity<?> response2 = testController.test();

        // Then
        @SuppressWarnings("unchecked")
        Map<String, Object> body1 = (Map<String, Object>) response1.getBody();
        @SuppressWarnings("unchecked")
        Map<String, Object> body2 = (Map<String, Object>) response2.getBody();
        
        assertNotEquals(body1.get("timestamp"), body2.get("timestamp"));
    }

    @Test
    void protectedEndpoint_returnsDifferentTimestampsOnMultipleCalls() throws InterruptedException {
        // When
        ResponseEntity<?> response1 = testController.protectedEndpoint();
        Thread.sleep(10);
        ResponseEntity<?> response2 = testController.protectedEndpoint();

        // Then
        @SuppressWarnings("unchecked")
        Map<String, Object> body1 = (Map<String, Object>) response1.getBody();
        @SuppressWarnings("unchecked")
        Map<String, Object> body2 = (Map<String, Object>) response2.getBody();
        
        assertNotEquals(body1.get("timestamp"), body2.get("timestamp"));
    }

    @Test
    void test_messagesAreDifferent() {
        // When
        ResponseEntity<?> testResponse = testController.test();
        ResponseEntity<?> protectedResponse = testController.protectedEndpoint();

        // Then
        @SuppressWarnings("unchecked")
        Map<String, Object> testBody = (Map<String, Object>) testResponse.getBody();
        @SuppressWarnings("unchecked")
        Map<String, Object> protectedBody = (Map<String, Object>) protectedResponse.getBody();
        
        assertNotEquals(testBody.get("message"), protectedBody.get("message"));
    }
}
package com.bank.paymentapplication.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @Test
    void handleAllExceptions_withGenericException() {
        // Given
        Exception exception = new Exception("Test exception message");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleAllExceptions(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(500, body.get("status"));
        assertEquals("Internal Server Error", body.get("error"));
        assertEquals("Something went wrong on our side. Please try again later.", body.get("message"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    void handleAllExceptions_withNullPointerException() {
        // Given
        NullPointerException exception = new NullPointerException("Null value encountered");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleAllExceptions(exception);

        // Then
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().get("status"));
    }

    @Test
    void handleAllExceptions_withRuntimeException() {
        // Given
        RuntimeException exception = new RuntimeException("Runtime error occurred");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleAllExceptions(exception);

        // Then
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Internal Server Error", response.getBody().get("error"));
    }

    @Test
    void handleBadInput_withIllegalArgumentException() {
        // Given
        IllegalArgumentException exception = 
                new IllegalArgumentException("Invalid input provided");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleBadInput(exception);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        
        Map<String, Object> body = response.getBody();
        assertEquals(400, body.get("status"));
        assertEquals("Bad Request", body.get("error"));
        assertEquals("Invalid input provided", body.get("message"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    void handleBadInput_withEmptyMessage() {
        // Given
        IllegalArgumentException exception = new IllegalArgumentException("");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleBadInput(exception);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("", response.getBody().get("message"));
    }

    @Test
    void handleBadInput_withNullMessage() {
        // Given
        IllegalArgumentException exception = new IllegalArgumentException();

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleBadInput(exception);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void handleBadInput_withComplexMessage() {
        // Given
        String complexMessage = "Field 'amount' must be greater than zero and field 'account' cannot be null";
        IllegalArgumentException exception = new IllegalArgumentException(complexMessage);

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleBadInput(exception);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(complexMessage, response.getBody().get("message"));
    }

    @Test
    void handleAllExceptions_responseBodyStructure() {
        // Given
        Exception exception = new Exception("Test");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleAllExceptions(exception);

        // Then
        Map<String, Object> body = response.getBody();
        assertTrue(body.containsKey("timestamp"));
        assertTrue(body.containsKey("status"));
        assertTrue(body.containsKey("error"));
        assertTrue(body.containsKey("message"));
        assertEquals(4, body.size());
    }

    @Test
    void handleBadInput_responseBodyStructure() {
        // Given
        IllegalArgumentException exception = new IllegalArgumentException("Bad data");

        // When
        ResponseEntity<Map<String, Object>> response = 
                globalExceptionHandler.handleBadInput(exception);

        // Then
        Map<String, Object> body = response.getBody();
        assertTrue(body.containsKey("timestamp"));
        assertTrue(body.containsKey("status"));
        assertTrue(body.containsKey("error"));
        assertTrue(body.containsKey("message"));
        assertEquals(4, body.size());
    }

    @Test
    void handleAllExceptions_withDifferentExceptionTypes() {
        // Test with ArrayIndexOutOfBoundsException
        Exception exception1 = new ArrayIndexOutOfBoundsException("Index out of bounds");
        ResponseEntity<Map<String, Object>> response1 = 
                globalExceptionHandler.handleAllExceptions(exception1);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response1.getStatusCode());

        // Test with IllegalStateException
        Exception exception2 = new IllegalStateException("Illegal state");
        ResponseEntity<Map<String, Object>> response2 = 
                globalExceptionHandler.handleAllExceptions(exception2);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response2.getStatusCode());
    }
}
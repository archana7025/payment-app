package com.bank.paymentapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public ResponseEntity<?> test() {
        return ResponseEntity.ok(Map.of(
            "message", "API is working!",
            "timestamp", System.currentTimeMillis()
        ));
    }

    @GetMapping("/protected")
    public ResponseEntity<?> protectedEndpoint() {
        return ResponseEntity.ok(Map.of(
            "message", "You accessed a protected endpoint!",
            "timestamp", System.currentTimeMillis()
        ));
    }
}
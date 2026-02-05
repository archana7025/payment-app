package com.bank.consumerservice.service;

import com.bank.consumerservice.dto.PaymentRequest;
import com.bank.consumerservice.dto.PaymentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class PaymentClientService {

    private final WebClient webClient;

    // Inject the payment service URL from properties
    public PaymentClientService(@Value("${payment.service.url}") String paymentServiceUrl) {
        this.webClient = WebClient.builder()
            .baseUrl(paymentServiceUrl)
            .build();
    }

    public Mono<PaymentResponse> createPayment(PaymentRequest request) {
        System.out.println("🌐 Calling Payment Service to create payment");
        return webClient.post()
            .uri("/api/payments")
            .header("Authorization", "Bearer " + getToken()) // You need to add token
            .bodyValue(request)
            .retrieve()
            .bodyToMono(PaymentResponse.class);
    }

    public Mono<PaymentResponse> getPayment(Long id) {
        System.out.println("🌐 Calling Payment Service to get payment ID: " + id);
        return webClient.get()
            .uri("/api/payments/" + id)
            .header("Authorization", "Bearer " + getToken()) // You need to add token
            .retrieve()
            .bodyToMono(PaymentResponse.class);
    }

    // TODO: Implement proper token management
    private String getToken() {
        System.out.println("🔐 Getting JWT token...");
        try {
            java.util.Map<String, String> loginRequest = new java.util.HashMap<>();
            loginRequest.put("username", "admin");
            loginRequest.put("password", "admin123");
            
            java.util.Map response = webClient.post()
                .uri("/api/login")
                .bodyValue(loginRequest)
                .retrieve()
                .bodyToMono(java.util.Map.class)
                .block();
            
            String token = (String) response.get("token");
            System.out.println("✅ Token received");
            return token;
        } catch (Exception e) {
            System.err.println("❌ Login failed: " + e.getMessage());
            e.printStackTrace();
            return "";
        }
    }
}
package com.bank.consumerservice.controller;

import com.bank.consumerservice.dto.PaymentRequest;
import com.bank.consumerservice.dto.PaymentResponse;
import com.bank.consumerservice.service.PaymentClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/consumer")
public class ConsumerController {

    @Autowired
    private PaymentClientService paymentClientService;
    @GetMapping("/test")  
    public String test() {
        return "Test successful";
    }

    @PostMapping("/create-payment")
    public Mono<PaymentResponse> createPayment(@RequestBody PaymentRequest request) {
        System.out.println("📥 Received create payment request");
        return paymentClientService.createPayment(request)
                .doOnSuccess(response -> System.out.println("📤 Sending response: " + response));
    }

    @GetMapping("/get-payment/{id}")
    public Mono<PaymentResponse> getPayment(@PathVariable Long id) {
        System.out.println("📥 Received get payment request for ID: " + id);
        return paymentClientService.getPayment(id)
                .doOnSuccess(response -> System.out.println("📤 Sending response: " + response));
    }
}
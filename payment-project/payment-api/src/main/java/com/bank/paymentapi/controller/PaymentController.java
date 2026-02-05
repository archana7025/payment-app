package com.bank.paymentapi.controller;

import com.bank.paymentcommon.dto.PaymentRequest;
import com.bank.paymentcommon.dto.PaymentResponse;
import com.bank.paymentservice.service.PaymentService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private static final Logger logger = LogManager.getLogger(PaymentController.class);
    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // POST - Create new payment
    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest request) {
        logger.info("Creating new payment request - from: {}, to: {}, amount: {}, note: {}",
                    request.getFromAccount(), request.getToAccount(),
                    request.getAmount(), request.getNote());

        PaymentResponse created = paymentService.createNewPayment(request);

        logger.info("Payment created successfully - ID: {}", created.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET - Retrieve ALL payments
    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getAllPayments() {
        logger.info("Request to fetch all payments");
        
        List<PaymentResponse> payments = paymentService.getAllPayments();
        
        logger.info("Retrieved {} payments", payments.size());
        return ResponseEntity.ok(payments);
    }

    // GET - Retrieve payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPayment(@PathVariable Long id) {
        logger.debug("Request to fetch payment with ID: {}", id);

        PaymentResponse payment = paymentService.findPaymentById(id);

        if (payment != null) {
            logger.info("Payment retrieved successfully - ID: {}", id);
            return ResponseEntity.ok(payment);
        } else {
            logger.warn("Payment not found - ID: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // PUT - Update existing payment
    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponse> updatePayment(
            @PathVariable Long id,
            @RequestBody PaymentRequest request) {

        logger.info("Update request received for payment ID: {}", id);
        logger.debug("Update details - from: {}, to: {}, amount: {}, note: {}",
                     request.getFromAccount(), request.getToAccount(),
                     request.getAmount(), request.getNote());

        PaymentResponse updated = paymentService.updatePayment(id, request);

        if (updated != null) {
            logger.info("Payment updated successfully - ID: {}", id);
            return ResponseEntity.ok(updated);
        } else {
            logger.warn("Cannot update - Payment not found for ID: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // DELETE - Delete payment by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePayment(@PathVariable Long id) {
        logger.info("Delete request received for payment ID: {}", id);

        boolean deleted = paymentService.deletePayment(id);

        if (deleted) {
            logger.info("Payment deleted successfully - ID: {}", id);
            return ResponseEntity.ok("Payment deleted successfully");
        } else {
            logger.warn("Cannot delete - Payment not found for ID: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Payment not found with ID: " + id);
        }
    }
}
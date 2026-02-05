package com.bank.paymentservice.service;

import com.bank.paymentcommon.dto.PaymentRequest;
import com.bank.paymentcommon.dto.PaymentResponse;
import com.bank.paymentpersistence.entity.PaymentEntity;
import com.bank.paymentpersistence.repository.PaymentRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private static final Logger logger = LogManager.getLogger(PaymentService.class);
    private final PaymentRepository paymentRepository;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse createNewPayment(PaymentRequest request) {
        logger.debug("Starting to create new payment from request");

        PaymentEntity entity = new PaymentEntity(
                request.getFromAccount(),
                request.getToAccount(),
                request.getAmount(),
                request.getNote(),
                "PENDING"
        );

        logger.info("Saving new payment to database - from: {}, to: {}, amount: {}", 
                    entity.getFromAccount(), entity.getToAccount(), entity.getAmount());

        PaymentEntity saved = paymentRepository.save(entity);

        logger.info("Payment saved successfully - Generated ID: {}", saved.getId());

        return new PaymentResponse(
                saved.getId(),
                saved.getFromAccount(),
                saved.getToAccount(),
                saved.getAmount(),
                saved.getNote(),
                saved.getStatus()
        );
    }

    public List<PaymentResponse> getAllPayments() {
        logger.info("Fetching all payments from database");
        
        List<PaymentEntity> entities = paymentRepository.findAll();
        
        logger.info("Found {} payments in database", entities.size());
        
        return entities.stream()
                .map(entity -> new PaymentResponse(
                        entity.getId(),
                        entity.getFromAccount(),
                        entity.getToAccount(),
                        entity.getAmount(),
                        entity.getNote(),
                        entity.getStatus()
                ))
                .collect(Collectors.toList());
    }

    public PaymentResponse findPaymentById(Long id) {
        logger.debug("Looking up payment in database - ID: {}", id);

        Optional<PaymentEntity> optional = paymentRepository.findById(id);
        if (optional.isPresent()) {
            PaymentEntity entity = optional.get();
            logger.info("Payment found in database - ID: {}", id);
            return new PaymentResponse(
                    entity.getId(),
                    entity.getFromAccount(),
                    entity.getToAccount(),
                    entity.getAmount(),
                    entity.getNote(),
                    entity.getStatus()
            );
        }

        logger.warn("No payment found in database - ID: {}", id);
        return null;
    }

    public PaymentResponse updatePayment(Long id, PaymentRequest request) {
        logger.debug("Attempting to update payment - ID: {}", id);

        Optional<PaymentEntity> optional = paymentRepository.findById(id);
        if (optional.isPresent()) {
            PaymentEntity entity = optional.get();

            logger.info("Updating payment fields - ID: {}", id);
            entity.setFromAccount(request.getFromAccount());
            entity.setToAccount(request.getToAccount());
            entity.setAmount(request.getAmount());
            entity.setNote(request.getNote());
            entity.setStatus("UPDATED");

            PaymentEntity updated = paymentRepository.save(entity);

            logger.info("Payment updated and saved - ID: {}", updated.getId());
            return new PaymentResponse(
                    updated.getId(),
                    updated.getFromAccount(),
                    updated.getToAccount(),
                    updated.getAmount(),
                    updated.getNote(),
                    updated.getStatus()
            );
        }

        logger.warn("Cannot update - Payment not found - ID: {}", id);
        return null;
    }

    public boolean deletePayment(Long id) {
        logger.debug("Attempting to delete payment - ID: {}", id);

        if (paymentRepository.existsById(id)) {
            paymentRepository.deleteById(id);
            logger.info("Payment deleted from database - ID: {}", id);
            return true;
        }

        logger.warn("Cannot delete - Payment not found - ID: {}", id);
        return false;
    }
}
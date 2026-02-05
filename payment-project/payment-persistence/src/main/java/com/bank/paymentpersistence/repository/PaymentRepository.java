package com.bank.paymentpersistence.repository;


import com.bank.paymentpersistence.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
    // No need to write any method – Spring gives us:
    // save(), findById(), findAll(), deleteById() automatically
}
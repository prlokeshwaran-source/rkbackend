package com.rksolutions.payment.repository;

import com.rksolutions.payment.entity.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<Payment, Long> {
    Optional<Payment> findByTransactionId(String transactionId);
}

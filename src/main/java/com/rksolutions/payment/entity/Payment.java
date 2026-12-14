package com.rksolutions.payment.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.PaymentMethod;
import com.rksolutions.common.enums.PaymentStatus;
import com.rksolutions.customer.entity.Customer;
import com.rksolutions.order.entity.Order;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@org.springframework.data.mongodb.core.mapping.Document(collection = "payments")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Order order;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    private BigDecimal amount = BigDecimal.ZERO;

    private PaymentMethod paymentMethod = PaymentMethod.CASH;

    @org.springframework.data.mongodb.core.index.Indexed(unique = true, sparse = true)
    private String transactionId;

    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private LocalDateTime paidAt;

    private String notes;

    private Long collectedBy;
}

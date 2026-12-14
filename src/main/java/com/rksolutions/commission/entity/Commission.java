package com.rksolutions.commission.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.CommissionStatus;
import com.rksolutions.common.enums.CommissionType;
import com.rksolutions.customer.entity.Customer;
import com.rksolutions.order.entity.Order;
import com.rksolutions.payment.entity.Payment;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "commissions")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Commission extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User user;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Order order;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Payment payment;

    private CommissionType type = CommissionType.MEMBERSHIP;

    private BigDecimal amount = BigDecimal.ZERO;

    private CommissionStatus status = CommissionStatus.PENDING;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User approvedBy;

    private java.time.LocalDateTime approvedAt;

    private Long referenceId;

    private String remarks;
}

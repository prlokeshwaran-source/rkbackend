package com.rksolutions.membership.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.customer.entity.Customer;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@org.springframework.data.mongodb.core.mapping.Document(collection = "customer_memberships")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class CustomerMembership extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private MembershipPlan membershipPlan;

    private LocalDateTime startDate;

    private LocalDateTime expiryDate;

    private BigDecimal totalAmount = BigDecimal.ZERO;

    private BigDecimal discountAmount = BigDecimal.ZERO;

    private MembershipStatus status = MembershipStatus.ACTIVE;

    public enum MembershipStatus {
        ACTIVE,
        EXPIRED,
        CANCELLED
    }
}

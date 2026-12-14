package com.rksolutions.customer.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.CustomerStatus;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@org.springframework.data.mongodb.core.mapping.Document(collection = "customer_status_history")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class CustomerStatusHistory extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    private CustomerStatus oldStatus;

    private CustomerStatus newStatus;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User changedBy;

    private String remarks;

    private java.time.LocalDateTime changedAt = java.time.LocalDateTime.now();
}

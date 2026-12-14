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

import java.time.LocalDateTime;

@org.springframework.data.mongodb.core.mapping.Document(collection = "customers")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends BaseEntity {

    private String name;

    private String phone;

    private String email;

    private String city;

    private String interestedIn;

    private String remarks;

    private CustomerStatus status = CustomerStatus.NEW;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User createdBy;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User assignedTo;

    private LocalDateTime joinedAt;
}

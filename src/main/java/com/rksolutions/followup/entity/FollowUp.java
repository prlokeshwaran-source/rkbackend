package com.rksolutions.followup.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.FollowUpStatus;
import com.rksolutions.customer.entity.Customer;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@org.springframework.data.mongodb.core.mapping.Document(collection = "follow_ups")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class FollowUp extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User assignedTo;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User createdBy;

    private LocalDateTime scheduledAt;

    private LocalDateTime completedAt;

    private FollowUpStatus status = FollowUpStatus.PENDING;

    private String remarks;

    private String callType;
}

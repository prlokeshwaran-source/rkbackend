package com.rksolutions.notification.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.NotificationType;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@org.springframework.data.mongodb.core.mapping.Document(collection = "notifications")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Notification extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User user;

    private String title;

    private String message;

    private NotificationType type = NotificationType.SYSTEM;

    private Boolean isRead = false;

    private String referenceType;

    private Long referenceId;

    private Boolean isBroadcast = false;
}

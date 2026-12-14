package com.rksolutions.audit.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@org.springframework.data.mongodb.core.mapping.Document(collection = "audit_logs")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog extends BaseEntity {

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User user;

    private String action;

    private String module;

    private Long entityId;

    private String oldValue;

    private String newValue;

    private String ipAddress;

    private String userAgent;
}

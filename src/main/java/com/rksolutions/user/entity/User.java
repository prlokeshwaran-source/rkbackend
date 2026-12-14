package com.rksolutions.user.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.entity.Role;
import com.rksolutions.common.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Set;

@org.springframework.data.mongodb.core.mapping.Document(collection = "users")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity {

    private String name;

    @org.springframework.data.mongodb.core.index.Indexed(unique = true)
    private String phone;

    @org.springframework.data.mongodb.core.index.Indexed(unique = true)
    private String email;

    private String password;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Set<Role> roles;

    private UserStatus status = UserStatus.PENDING;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User manager;

    private String profileImage;

    private Boolean isApprovedByManager = false;
}

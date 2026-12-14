package com.rksolutions.common.entity;

import com.rksolutions.common.enums.RoleName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@org.springframework.data.mongodb.core.mapping.Document(collection = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @org.springframework.data.annotation.Id
    private Long id;

    @org.springframework.data.mongodb.core.index.Indexed(unique = true)
    private RoleName name;
}

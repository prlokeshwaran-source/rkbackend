package com.rksolutions.common.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class BaseEntity {
    @org.springframework.data.annotation.Id
    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}

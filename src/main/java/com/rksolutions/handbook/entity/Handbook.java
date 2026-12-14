package com.rksolutions.handbook.entity;

import com.rksolutions.common.entity.BaseEntity;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "handbooks")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class Handbook extends BaseEntity {

    private String title;

    private String description;

    private BigDecimal price = BigDecimal.ZERO;

    private BigDecimal commissionAmount = BigDecimal.ZERO;

    private Integer stock = 0;

    private String imageUrl;

    private Boolean active = true;

    private String category;

    private Boolean isDigital = false;
}

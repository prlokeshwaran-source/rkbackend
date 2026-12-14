package com.rksolutions.membership.entity;

import com.rksolutions.common.entity.BaseEntity;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "membership_plans")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class MembershipPlan extends BaseEntity {

    private String name;

    private BigDecimal price = BigDecimal.ZERO;

    private Integer duration;

    private BigDecimal commissionAmount = BigDecimal.ZERO;

    private Integer maxCustomers;

    private Boolean active = true;

    private String description;
}

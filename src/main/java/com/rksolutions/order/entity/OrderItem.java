package com.rksolutions.order.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.ItemType;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@org.springframework.data.mongodb.core.mapping.Document(collection = "order_items")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem extends BaseEntity {

    @org.springframework.data.annotation.Transient
    private Order order;

    private ItemType itemType;

    private Long itemId;

    private Integer quantity = 1;

    private BigDecimal price = BigDecimal.ZERO;

    private BigDecimal total = BigDecimal.ZERO;

    private String itemName;
}

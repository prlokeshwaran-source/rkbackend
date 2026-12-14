package com.rksolutions.order.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.OrderStatus;
import com.rksolutions.common.enums.PaymentStatus;
import com.rksolutions.customer.entity.Customer;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@org.springframework.data.mongodb.core.mapping.Document(collection = "orders")
@Data
@EqualsAndHashCode(callSuper = false, exclude = "items")
@NoArgsConstructor
@AllArgsConstructor
public class Order extends BaseEntity {

    @org.springframework.data.mongodb.core.index.Indexed(
            unique = true,
            partialFilter = "{ \"orderNumber\": { \"$type\": \"string\" } }")
    private String orderNumber;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private Customer customer;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User createdBy;

    private BigDecimal totalAmount = BigDecimal.ZERO;

    private BigDecimal discountAmount = BigDecimal.ZERO;

    private OrderStatus orderStatus = OrderStatus.PENDING;

    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private List<OrderItem> items;
}

package com.rksolutions.order.repository;

import com.rksolutions.order.entity.OrderItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends MongoRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
}

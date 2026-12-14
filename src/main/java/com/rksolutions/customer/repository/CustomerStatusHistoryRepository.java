package com.rksolutions.customer.repository;

import com.rksolutions.customer.entity.CustomerStatusHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerStatusHistoryRepository extends MongoRepository<CustomerStatusHistory, Long> {
    @Query("{'customer.$id': ?0}")
    List<CustomerStatusHistory> findByCustomerId(Long customerId);
}

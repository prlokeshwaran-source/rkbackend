package com.rksolutions.commission.repository;

import com.rksolutions.commission.entity.Commission;
import com.rksolutions.common.enums.CommissionStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommissionRepository extends MongoRepository<Commission, Long> {
    @Query("{'user.$id': ?0}")
    List<Commission> findByUserId(Long userId);

    List<Commission> findByStatus(CommissionStatus status);

    @Query("{'user.$id': ?0, 'status': ?1}")
    List<Commission> findByUserIdAndStatus(Long userId, CommissionStatus status);
}

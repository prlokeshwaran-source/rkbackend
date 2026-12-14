package com.rksolutions.membership.repository;

import com.rksolutions.membership.entity.CustomerMembership;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerMembershipRepository extends MongoRepository<CustomerMembership, Long> {
    @Query("{'customer.$id': ?0}")
    List<CustomerMembership> findByCustomerId(Long customerId);

    List<CustomerMembership> findByStatus(CustomerMembership.MembershipStatus status);
}

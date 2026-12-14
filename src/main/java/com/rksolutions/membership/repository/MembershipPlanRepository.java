package com.rksolutions.membership.repository;

import com.rksolutions.membership.entity.MembershipPlan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipPlanRepository extends MongoRepository<MembershipPlan, Long> {
    List<MembershipPlan> findByActiveTrue();
}

package com.rksolutions.training.repository;

import com.rksolutions.training.entity.TrainingResource;
import com.rksolutions.common.enums.ResourceType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingResourceRepository extends MongoRepository<TrainingResource, Long> {
    List<TrainingResource> findByActiveTrue();

    List<TrainingResource> findByResourceType(ResourceType resourceType);

    List<TrainingResource> findByCategory(String category);
}

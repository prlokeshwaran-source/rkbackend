package com.rksolutions.common.repository;

import com.rksolutions.common.entity.Role;
import com.rksolutions.common.enums.RoleName;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends MongoRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}

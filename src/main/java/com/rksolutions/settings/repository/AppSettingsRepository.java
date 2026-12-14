package com.rksolutions.settings.repository;

import com.rksolutions.settings.entity.AppSettings;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppSettingsRepository extends MongoRepository<AppSettings, Long> {
}

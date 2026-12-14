package com.rksolutions.notification.repository;

import com.rksolutions.notification.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends MongoRepository<Notification, Long> {
    @Query(value = "{'user.$id': ?0, 'isRead': false}", sort = "{'createdAt': -1}")
    List<Notification> findByUserIdAndIsReadFalseOrderByCreatedAtDesc(Long userId);

    @Query(value = "{'user.$id': ?0}", sort = "{'createdAt': -1}")
    Page<Notification> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    @Query(value = "{'user.$id': ?0}", sort = "{'createdAt': -1}")
    List<Notification> findTop10ByUserIdOrderByCreatedAtDesc(Long userId);
}

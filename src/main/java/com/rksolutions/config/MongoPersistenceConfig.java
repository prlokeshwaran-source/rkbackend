package com.rksolutions.config;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.entity.Role;
import com.rksolutions.order.entity.Order;
import com.rksolutions.order.entity.OrderItem;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Configuration
public class MongoPersistenceConfig {

    @Bean
    MongoTransactionManager transactionManager(MongoDatabaseFactory databaseFactory) {
        return new MongoTransactionManager(databaseFactory);
    }

    @Getter
    @Setter
    @Document("id_counters")
    static class IdCounter {
        @Id
        private String id;
        private long sequence;
    }

    @Component
    static class MongoEntityListener {
        private final MongoTemplate mongoTemplate;

        MongoEntityListener(MongoTemplate mongoTemplate) {
            this.mongoTemplate = mongoTemplate;
        }

        @EventListener
        public void beforeConvert(BeforeConvertEvent<?> event) {
            Object entity = event.getSource();
            if (entity instanceof BaseEntity baseEntity) {
                prepareBaseEntity(baseEntity, event.getCollectionName());
                if (baseEntity instanceof Order order && order.getItems() != null) {
                    for (OrderItem item : order.getItems()) {
                        prepareBaseEntity(item, "order_items");
                    }
                }
            } else if (entity instanceof Role role && role.getId() == null) {
                role.setId(nextId(event.getCollectionName()));
            }
        }

        private void prepareBaseEntity(BaseEntity entity, String collection) {
            if (entity.getId() == null) {
                entity.setId(nextId(collection));
            }
            LocalDateTime now = LocalDateTime.now();
            if (entity.getCreatedAt() == null) {
                entity.setCreatedAt(now);
            }
            entity.setUpdatedAt(now);
        }

        private long nextId(String collection) {
            IdCounter counter = mongoTemplate.findAndModify(
                    Query.query(Criteria.where("_id").is(collection)),
                    new Update().inc("sequence", 1),
                    FindAndModifyOptions.options().upsert(true).returnNew(true),
                    IdCounter.class);
            if (counter == null) {
                throw new IllegalStateException("Could not allocate MongoDB id for " + collection);
            }
            return counter.getSequence();
        }
    }
}

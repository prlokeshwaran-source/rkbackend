package com.rksolutions.config;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.entity.Role;
import com.rksolutions.order.entity.Order;
import com.rksolutions.order.entity.OrderItem;
import org.bson.Document;
import org.springframework.context.ApplicationListener;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/** Assigns numeric IDs before MongoDB converts domain objects into documents. */
@Component
public class MongoEntityListener implements ApplicationListener<BeforeConvertEvent<?>> {

    private final MongoTemplate mongoTemplate;

    public MongoEntityListener(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public void onApplicationEvent(BeforeConvertEvent<?> event) {
        Object entity = event.getSource();
        String collection = event.getCollectionName();

        if (entity instanceof BaseEntity baseEntity) {
            prepareBaseEntity(baseEntity, collection);
            if (baseEntity instanceof Order order && order.getItems() != null) {
                for (OrderItem item : order.getItems()) {
                    prepareBaseEntity(item, "order_items");
                }
            }
        } else if (entity instanceof Role role && role.getId() == null) {
            role.setId(nextId(collection));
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
        Query counterQuery = Query.query(Criteria.where("_id").is(collection));
        if (!mongoTemplate.exists(counterQuery, MongoPersistenceConfig.IdCounter.class)) {
            Query highestIdQuery = new Query()
                    .with(Sort.by(Sort.Direction.DESC, "_id"))
                    .limit(1);
            highestIdQuery.fields().include("_id");
            Document highestIdDocument = mongoTemplate.findOne(highestIdQuery, Document.class, collection);
            Object highestId = highestIdDocument == null ? null : highestIdDocument.get("_id");
            long currentMaximum = highestId instanceof Number number ? number.longValue() : 0L;

            mongoTemplate.upsert(
                    counterQuery,
                    new Update().max("sequence", currentMaximum),
                    MongoPersistenceConfig.IdCounter.class);
        }

        MongoPersistenceConfig.IdCounter counter = mongoTemplate.findAndModify(
                counterQuery,
                new Update().inc("sequence", 1),
                FindAndModifyOptions.options().upsert(true).returnNew(true),
                MongoPersistenceConfig.IdCounter.class);

        if (counter == null) {
            throw new IllegalStateException("Could not allocate MongoDB id for " + collection);
        }
        return counter.getSequence();
    }
}

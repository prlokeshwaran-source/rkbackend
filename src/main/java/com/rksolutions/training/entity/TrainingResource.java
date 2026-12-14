package com.rksolutions.training.entity;

import com.rksolutions.common.entity.BaseEntity;
import com.rksolutions.common.enums.ResourceType;
import com.rksolutions.user.entity.User;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@org.springframework.data.mongodb.core.mapping.Document(collection = "training_resources")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class TrainingResource extends BaseEntity {

    private String title;

    private String description;

    private ResourceType resourceType;

    private String fileUrl;

    private String thumbnailUrl;

    private Boolean active = true;

    private String category;

    @org.springframework.data.mongodb.core.mapping.DBRef
    private User createdBy;
}

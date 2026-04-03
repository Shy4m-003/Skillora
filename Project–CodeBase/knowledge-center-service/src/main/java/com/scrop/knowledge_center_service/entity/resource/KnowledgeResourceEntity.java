package com.scrop.knowledge_center_service.entity.resource;

import com.scrop.knowledge_center_service.enums.ResourceType;
import jakarta.persistence.*;
import lombok.Data;


import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "knowledge_resources")
@Data
public class KnowledgeResourceEntity {

    @Id
    private UUID id;

    private String tutorId;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private ResourceType resourceType;

    private String url;
    private Integer durationSeconds;
    private Double sizeMb;

    private Instant createdAt;
    private Instant updatedAt;
}

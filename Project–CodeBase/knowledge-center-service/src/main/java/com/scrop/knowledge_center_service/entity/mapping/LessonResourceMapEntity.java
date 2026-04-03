package com.scrop.knowledge_center_service.entity.mapping;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(
        name = "lesson_resource_map",
        indexes = {
                @Index(name = "idx_lesson_order", columnList = "lesson_id, display_order"),
                @Index(name = "idx_resource", columnList = "resource_id")
        },
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"lesson_id", "resource_id"})
        }
)
public class LessonResourceMapEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String lessonId;

    @Column(nullable = false)
    private UUID resourceId;

    @Column(nullable = false)
    private Integer displayOrder;
}


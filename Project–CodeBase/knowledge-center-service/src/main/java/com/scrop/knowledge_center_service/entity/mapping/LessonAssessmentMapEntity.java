package com.scrop.knowledge_center_service.entity.mapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;
@Entity
@Table(
        name = "lesson_assessment_map",
        indexes = {
                @Index(name = "idx_lesson_assessment", columnList = "lesson_id"),
                @Index(name = "idx_assessment", columnList = "assessment_id")
        }
)
@Data
public class LessonAssessmentMapEntity {
    @Id
    private UUID id;

    private String lessonId;
    private UUID assessmentId;
}

package com.scrop.knowledge_center_service.entity.assessment;

import com.scrop.knowledge_center_service.enums.AssessmentType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "assessments")
@Data
public class AssessmentMetadataEntity {

    @Id
    private UUID id;
    private String assessmentId; // quizId or assignmentId

    @Enumerated(EnumType.STRING)
    private AssessmentType type; // QUIZ | ASSIGNMENT

    private Integer durationSeconds;
    private Instant createdAt;
    private Instant updatedAt;

}

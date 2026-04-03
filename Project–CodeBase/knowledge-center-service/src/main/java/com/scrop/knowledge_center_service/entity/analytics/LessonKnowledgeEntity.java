package com.scrop.knowledge_center_service.entity.analytics;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


import java.time.Instant;
@Entity
@Table(name = "lesson_knowledge")
@Data
public class LessonKnowledgeEntity {

    @Id
    private String lessonId;
    @Column(nullable = true)
    private String courseId;
    @Column(nullable = true)
    private String moduleId;
    private Integer streamDurationSeconds = 0;
    private Integer assessmentDurationSeconds = 0;
    private Integer totalDurationSeconds = 0;
    private Integer estimatedReadTime = 0;
    private Instant lastUpdated;

}

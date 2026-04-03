package com.scrop.knowledge_center_service.entity.analytics;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;


import java.time.Instant;

@Entity
@Table(name = "module_knowledge")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ModuleKnowledgeEntity {

    @Id
    private String moduleId;
    @Column(nullable = true)
    private String courseId;
    private Integer lessonDurationSeconds = 0;
    private Integer assessmentDurationSeconds = 0;
    private Integer totalDurationSeconds = 0;
    private Instant lastUpdated;

    public ModuleKnowledgeEntity(String moduleId, String courseId, Instant now) {
        this.moduleId = moduleId;
        this.courseId = courseId;
        this.lessonDurationSeconds = 0;
        this.assessmentDurationSeconds = 0;
        this.totalDurationSeconds = 0;
        this.lastUpdated = now;
    }
}

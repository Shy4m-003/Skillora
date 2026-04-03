package com.scrop.knowledge_center_service.entity.analytics;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "course_knowledge")
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class CourseKnowledgeEntity {

    @Id
    private String courseId;
    private Integer totalDurationSeconds = 0;
    private Instant lastUpdated;

    public CourseKnowledgeEntity(String courseId, int i, Instant now) {
        this.courseId = courseId;
        this.totalDurationSeconds = i;
        this.lastUpdated = now;
    }
}

package com.scrop.edwix.content_service.entity.content;

import com.scrop.edwix.content_service.entity.analytics.PerformanceStats;
import com.scrop.edwix.content_service.entity.analytics.RankingSnapshot;
import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.enums.CourseStatus;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Document(collection = "courses")
public class CourseEntity {
    @Id
    private String courseId;
    private String tutorId;
    private String title;
    private String domain;
    private String description;
    private String language;
    private CourseLevel level;
    private Set<String> tags;

    private CourseStatus status;   // DRAFT | PUBLISHED | ARCHIVED
    private Instant createdAt;
    private Instant updatedAt;

    // structure
    private List<ModuleEntity> modules;

    // ranking & analytics
    private RankingSnapshot ranking;

    // content performance
    private PerformanceStats performance;
}

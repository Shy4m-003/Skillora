package com.scrop.enrollment_microservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "lesson_time_aggregate")
@Data
public class LessonTimeAggregate {
    @Id
    @GeneratedValue
    private UUID id;
    private UUID enrollmentId;
    private String lessonId;
    private Long totalStreamSeconds;
    private Integer totalSessions;
    private LocalDateTime updatedAt;
}

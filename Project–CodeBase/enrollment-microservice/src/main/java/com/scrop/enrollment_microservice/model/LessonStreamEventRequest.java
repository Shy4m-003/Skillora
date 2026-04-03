package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class LessonStreamEventRequest {

    private UUID enrollmentId;
    private String moduleId;
    private String lessonId;
    private Integer sessionDurationSeconds;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
}

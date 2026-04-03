package com.scrop.enrollment_microservice.model;

import lombok.Data;

@Data
public class LessonTimelineDto {
    private String lessonId;
    private Integer streamDurationSeconds;
    private Integer assessmentDurationSeconds;
    private Integer totalDurationSeconds;
    private Integer estimatedReadTime;
}

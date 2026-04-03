package com.scrop.knowledge_center_service.model.timelines;

import lombok.Data;


@Data
public class LessonTimelineResponse {
    private String lessonId;
    private Integer streamDurationSeconds;
    private Integer assessmentDurationSeconds;
    private Integer totalDurationSeconds;
    private Integer estimatedReadTime;
}

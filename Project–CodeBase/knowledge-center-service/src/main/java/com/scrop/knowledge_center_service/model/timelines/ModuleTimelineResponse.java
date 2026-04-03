package com.scrop.knowledge_center_service.model.timelines;

import lombok.Data;

import java.util.List;

@Data
public class ModuleTimelineResponse {
    private String moduleId;
    private Integer totalDurationSeconds;
    private Integer lessonDurationSeconds;
    private Integer assessmentDurationSeconds;
    private List<LessonTimelineResponse> lessons;
}

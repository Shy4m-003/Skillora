package com.scrop.knowledge_center_service.model.timelines;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class CourseTimelineResponse {
    private String courseId;
    private Integer totalDurationSeconds;
    private Instant generatedAt;
    private List<ModuleTimelineResponse> modules;
}

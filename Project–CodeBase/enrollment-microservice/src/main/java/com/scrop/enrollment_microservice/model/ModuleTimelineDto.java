package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.List;
@Data
public class ModuleTimelineDto {
    private String moduleId;
    private Integer totalDurationSeconds;
    private Integer lessonDurationSeconds;
    private Integer assessmentDurationSeconds;
    private List<LessonTimelineDto> lessons;
}

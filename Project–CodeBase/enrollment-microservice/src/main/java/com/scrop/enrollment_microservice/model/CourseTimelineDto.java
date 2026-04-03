package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class CourseTimelineDto {
    private String courseId;
    private Long courseTotalTimelineSeconds;
    private List<ModuleTimelineDto> modules;
}

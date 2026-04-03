package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class CourseStructureDto {
    private String courseId;
    private List<ModuleOrderDto> modules;
}

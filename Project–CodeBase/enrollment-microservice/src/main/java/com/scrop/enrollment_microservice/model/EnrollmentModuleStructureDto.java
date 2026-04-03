package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EnrollmentModuleStructureDto {
    private UUID enrollmentId;
    private String courseId;
    private String moduleId;
    private Integer sequenceOrder;
    private LocalDateTime createdAt;
}

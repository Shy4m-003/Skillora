package com.scrop.enrollment_microservice.model;

import lombok.Data;

@Data
public class EnrollmentDto {
    private String courseId;
    private Long studentId;
}

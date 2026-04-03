package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.UUID;

@Data
public class EnrollmentResponseDto {
    private UUID enrollmentId;
}

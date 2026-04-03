package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.UUID;

@Data
public class DailyLearningActivityRequest {
    private UUID enrollmentId;
    private Long sessionDurationSeconds;
}

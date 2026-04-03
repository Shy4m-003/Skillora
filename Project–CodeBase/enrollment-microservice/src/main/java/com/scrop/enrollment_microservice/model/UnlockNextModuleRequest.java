package com.scrop.enrollment_microservice.model;

import lombok.Data;

import java.util.UUID;

@Data
public class UnlockNextModuleRequest {
    private UUID enrollmentId;
    private String moduleId;
}

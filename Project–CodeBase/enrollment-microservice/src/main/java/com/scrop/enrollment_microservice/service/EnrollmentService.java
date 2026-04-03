package com.scrop.enrollment_microservice.service;


import com.scrop.enrollment_microservice.model.UnlockNextModuleRequest;
import com.scrop.enrollment_microservice.model.UnlockNextModuleResponse;

import java.util.UUID;

public interface EnrollmentService {

    UUID enroll(Long userId, String courseId);
    UnlockNextModuleResponse unlockNextModule(
            UnlockNextModuleRequest request);
    String getCourseId(Long userId);
}

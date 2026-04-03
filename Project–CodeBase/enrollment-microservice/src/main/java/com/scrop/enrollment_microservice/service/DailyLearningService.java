package com.scrop.enrollment_microservice.service;

import com.scrop.enrollment_microservice.model.DailyLearningActivityRequest;

public interface DailyLearningService {
    void recordLearning(DailyLearningActivityRequest request);
}

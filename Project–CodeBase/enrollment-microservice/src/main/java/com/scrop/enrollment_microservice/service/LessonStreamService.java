package com.scrop.enrollment_microservice.service;

import com.scrop.enrollment_microservice.model.LessonStreamEventRequest;

public interface LessonStreamService {
    void recordLessonStream(LessonStreamEventRequest request);
}

package com.scrop.knowledge_center_service.model;

import lombok.Data;

@Data
public class LessonCreatedEvent {
    private String lessonId;
    private String moduleId;
    private String courseId;
}

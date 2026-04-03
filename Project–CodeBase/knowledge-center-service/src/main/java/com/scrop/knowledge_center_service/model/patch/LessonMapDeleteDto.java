package com.scrop.knowledge_center_service.model.patch;

import lombok.Data;

import java.util.UUID;

@Data
public class LessonMapDeleteDto {
    private UUID id;
    private String lessonId;
    private UUID resourceId;
}

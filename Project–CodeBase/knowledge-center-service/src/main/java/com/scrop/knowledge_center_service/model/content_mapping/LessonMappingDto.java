package com.scrop.knowledge_center_service.model.content_mapping;

import lombok.Data;

import java.util.UUID;

@Data
public class LessonMappingDto {
    private String lessonId;
    private UUID resourceId;
    private Integer order;
}

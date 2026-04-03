package com.scrop.knowledge_center_service.model;

import lombok.Data;


@Data
public class ModuleCreatedEvent {
    private String moduleId;
    private String courseId;
}

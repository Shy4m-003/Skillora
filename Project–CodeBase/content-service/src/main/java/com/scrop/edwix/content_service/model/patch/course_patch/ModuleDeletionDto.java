package com.scrop.edwix.content_service.model.patch.course_patch;

import lombok.Data;

@Data
public class ModuleDeletionDto {
    private String courseId;
    private String tutorId;
    private String moduleId;
}

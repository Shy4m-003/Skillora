package com.scrop.edwix.content_service.model.patch.course_patch;

import lombok.Data;

@Data
public class LessonDeletionDto {
    private String courseId;
    private String moduleId;
    private String tutorId;
    private String lessonId;
}

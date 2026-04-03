package com.scrop.edwix.content_service.model.patch.order_patch;

import lombok.Data;

import java.util.List;

@Data
public class LessonReorderDto {
    private String courseId;
    private String moduleId;
    private List<String> lessonIds; // FINAL ORDER FROM UI
}

package com.scrop.edwix.content_service.model.course;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ModuleDto {
    private String moduleId;
    private String title;
    private String description;
    private List<String> lessonIds;        // reference to lessons
    private List<String> quizIds;          // reference to quizzes
    private List<String> assignmentIds;
}

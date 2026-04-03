package com.scrop.edwix.content_service.entity.content;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ModuleEntity {
    private String moduleId;
    private String title;
    private String description;
    private int order;
    private List<String> lessonIds;        // reference to lessons
    private List<String> quizIds;          // reference to quizzes
    private List<String> assignmentIds;    // reference to assignments
}

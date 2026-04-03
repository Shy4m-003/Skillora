package com.scrop.recommendation_service.model;

import lombok.Data;

import java.util.List;

@Data
public class ModuleDto {
    private String moduleId;
    private String title;
    private String description;
    private List<String> lessonIds;        // reference to lessons
    private List<String> quizIds;          // reference to quizzes
    private List<String> assignmentIds;
}

package com.scrop.evaluation_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class QuizEntity {
    private String id;

    private String courseId;
    private String moduleId;

    private String title;
    private String description;

    private List<QuizQuestion> questions;
}

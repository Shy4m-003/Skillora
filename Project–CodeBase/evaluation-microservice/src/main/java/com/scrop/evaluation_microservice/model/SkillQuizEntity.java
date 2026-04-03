package com.scrop.evaluation_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class SkillQuizEntity {
    private String id;
    private String skillId;
    private String title;
    private String description;

    private List<QuizQuestion> questions;
}

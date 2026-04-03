package com.scrop.edwix.content_service.model.assessment;

import lombok.Data;

import java.util.List;

@Data
public class SkillQuizDto {
    private String skillId;
    private String title;
    private String description;
    private List<QuizQuestionDto> questions;

}

package com.scrop.evaluation_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class SkillQuizSubmissionRequest {
    private Long userId;
    private String quizId;
    private String skillId;
    private List<AnswerDto> answers;
}

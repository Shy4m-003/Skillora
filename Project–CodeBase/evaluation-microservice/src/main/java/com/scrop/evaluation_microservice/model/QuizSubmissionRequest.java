package com.scrop.evaluation_microservice.model;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class QuizSubmissionRequest {
    private UUID enrollmentId;
    private String quizId;
    private List<AnswerDto> answers;
}

package com.scrop.edwix.content_service.model.assessment;

import lombok.Data;

import java.util.List;

@Data
public class QuizQuestionDto {

    private String question;
    private List<String> options;
    private int correctOptionIndex;
    private int marks;
}

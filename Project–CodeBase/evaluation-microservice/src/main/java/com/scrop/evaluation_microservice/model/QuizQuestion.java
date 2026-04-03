package com.scrop.evaluation_microservice.model;

import lombok.Data;

import java.util.List;

@Data
public class QuizQuestion {
    private String id;
    private String question;
    private List<String> options;
    private int correctOptionIndex;
    private int marks;
}

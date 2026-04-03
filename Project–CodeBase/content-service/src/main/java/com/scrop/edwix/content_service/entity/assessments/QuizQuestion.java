package com.scrop.edwix.content_service.entity.assessments;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.util.List;

@Getter
@Setter
public class QuizQuestion {
    private String id;
    private String question;
    private List<String> options;
    private int correctOptionIndex;
    private int marks;
}

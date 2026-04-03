package com.scrop.edwix.content_service.entity.assessments;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@Document(collection = "quizzes")
public class QuizEntity {
    @Id
    private String id;

    private String courseId;
    private String moduleId;

    private String title;
    private String description;
     
    private List<QuizQuestion> questions;
}

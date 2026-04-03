package com.scrop.edwix.content_service.entity.assessments;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "skill_quizzes")
public class SkillQuizEntity {
    @Id
    private String id;
    private String skillId;
    private String title;
    private String description;

    private List<QuizQuestion> questions;
}

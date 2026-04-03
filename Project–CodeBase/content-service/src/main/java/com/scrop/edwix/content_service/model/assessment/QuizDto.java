package com.scrop.edwix.content_service.model.assessment;


import lombok.Data;

import java.util.List;
@Data
public class QuizDto {

    private String courseId;
    private String moduleId;

    private String title;
    private String description;

    private List<QuizQuestionDto> questions;
}

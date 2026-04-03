package com.scrop.evaluation_microservice.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuizSubmissionResponse {
    private Integer obtainedMarks;
    private Integer totalMarks;
    private Double percentage;
    private Boolean passed;
}

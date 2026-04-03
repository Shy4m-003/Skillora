package com.scrop.evaluation_microservice.model;

import lombok.Data;

@Data
public class AnswerDto {
    private String questionId;
    private Integer selectedOptionIndex;
}

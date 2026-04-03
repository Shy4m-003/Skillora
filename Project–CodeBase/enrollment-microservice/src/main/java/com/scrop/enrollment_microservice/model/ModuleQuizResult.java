package com.scrop.enrollment_microservice.model;

import lombok.Data;

@Data
public class ModuleQuizResult {
    private boolean allQuizzesCompleted;
    private double aggregatePercentage;
}

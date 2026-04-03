package com.scrop.evaluation_microservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModuleQuizResult {
    private boolean allQuizzesCompleted;
    private double aggregatePercentage;
}

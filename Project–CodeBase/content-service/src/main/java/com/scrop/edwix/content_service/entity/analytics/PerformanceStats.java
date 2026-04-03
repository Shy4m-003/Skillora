package com.scrop.edwix.content_service.entity.analytics;

import lombok.Data;

@Data
public class PerformanceStats {
    private double completionRateAvg;
    private double learnerSatisfaction;      // rating
    private double contentSurvivalRate;      // how long users stay

    private long enrollments;
    private long completions;
    private long reviews;
}

package com.scrop.edwix.content_service.model.analytics;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class RankingSnapshotDto {

    private double coldStartScore;
    private double performanceScore;
    private double tutorReputationScore;
    private double finalScore;
    private Instant lastEvaluatedAt;
}

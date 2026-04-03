package com.scrop.edwix.content_service.entity.analytics;

import lombok.Data;

import java.time.Instant;

@Data

public class RankingSnapshot {
    private double baseRank;          // cold start rank
    private double performanceRank;   // updated by performance
    private double finalRank;         // combined

    private Instant lastEvaluatedAt;
}

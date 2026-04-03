package com.scrop.evaluation_microservice.entitty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "learning_trend_aggregate")
@Data
public class LearningTrendAggregate {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;

    private Double recentAverage;
    private Double improvementRate;
    private Double consistencyScore;

    private LocalDateTime lastCalculatedAt;
}

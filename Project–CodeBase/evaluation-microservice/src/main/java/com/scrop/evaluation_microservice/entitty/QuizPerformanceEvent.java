package com.scrop.evaluation_microservice.entitty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "quiz_performance_event")
@Data
public class QuizPerformanceEvent {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;
    private String moduleId;
    private String quizId;

    private Double percentage;

    private Integer attemptNumber;

    private LocalDateTime attemptedAt;
}

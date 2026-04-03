package com.scrop.evaluation_microservice.entitty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "module_aggregate")
@Data
public class ModuleEvaluationSummary {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID enrollmentId;
    private String moduleId;

    private Integer totalObtainedMarks;
    private Integer totalMaxMarks;

    private Double aggregatePercentage;

    private Boolean passed; // >= 70%

    private LocalDateTime updatedAt;
}

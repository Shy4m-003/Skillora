package com.scrop.evaluation_microservice.repositories;

import com.scrop.evaluation_microservice.entitty.ModuleEvaluationSummary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ModuleEvaluationSummaryRepository extends JpaRepository<ModuleEvaluationSummary, UUID> {
    Optional<ModuleEvaluationSummary> findByEnrollmentIdAndModuleId(
            UUID enrollmentId,
            String moduleId
    );
}

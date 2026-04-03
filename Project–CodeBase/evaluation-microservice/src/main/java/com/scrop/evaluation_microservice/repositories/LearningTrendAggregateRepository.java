package com.scrop.evaluation_microservice.repositories;

import com.scrop.evaluation_microservice.entitty.LearningTrendAggregate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LearningTrendAggregateRepository extends JpaRepository<LearningTrendAggregate, UUID> {

    Optional<LearningTrendAggregate> findByEnrollmentId(UUID enrollmentId);
}

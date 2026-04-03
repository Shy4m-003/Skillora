package com.scrop.evaluation_microservice.repositories;

import com.scrop.evaluation_microservice.entitty.QuizPerformanceEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuizPerformanceEventRepository extends JpaRepository<QuizPerformanceEvent, UUID> {
}

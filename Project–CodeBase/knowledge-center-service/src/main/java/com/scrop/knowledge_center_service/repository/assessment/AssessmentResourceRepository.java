package com.scrop.knowledge_center_service.repository.assessment;

import com.scrop.knowledge_center_service.entity.assessment.AssessmentMetadataEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AssessmentResourceRepository extends JpaRepository<AssessmentMetadataEntity, UUID> {
    Optional<AssessmentMetadataEntity> findByAssessmentId(String mongoAssessmentId);
}

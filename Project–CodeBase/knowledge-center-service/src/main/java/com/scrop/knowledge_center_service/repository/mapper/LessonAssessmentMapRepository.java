package com.scrop.knowledge_center_service.repository.mapper;

import com.scrop.knowledge_center_service.entity.mapping.LessonAssessmentMapEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LessonAssessmentMapRepository extends JpaRepository<LessonAssessmentMapEntity, UUID> {
    List<LessonAssessmentMapEntity> findByAssessmentId(UUID assessmentId);
}

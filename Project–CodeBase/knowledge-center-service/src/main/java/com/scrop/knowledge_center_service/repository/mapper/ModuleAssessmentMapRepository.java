package com.scrop.knowledge_center_service.repository.mapper;

import com.scrop.knowledge_center_service.entity.mapping.ModuleAssessmentMapEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ModuleAssessmentMapRepository extends JpaRepository<ModuleAssessmentMapEntity, UUID>
{
    List<ModuleAssessmentMapEntity> findByAssessmentId(UUID dbId);
}

package com.scrop.knowledge_center_service.converter;

import com.scrop.knowledge_center_service.entity.assessment.AssessmentMetadataEntity;
import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class AssessmentConverter {

    public AssessmentMetadataEntity toEntity(AssessmentMetadataDTO dto){
        AssessmentMetadataEntity e = new AssessmentMetadataEntity();
        e.setId(UUID.randomUUID());
        e.setAssessmentId(dto.getAssessmentId());
        e.setType(dto.getType());
        e.setDurationSeconds(dto.getEstimatedDurationSeconds());
        e.setCreatedAt(Instant.now());
        e.setUpdatedAt(Instant.now());
        return e;
    }
}

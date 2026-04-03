package com.scrop.knowledge_center_service.service;

import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;

import java.util.UUID;

public interface AssessmentService {
    UUID upload(AssessmentMetadataDTO dto);
}

package com.scrop.knowledge_center_service.service;

import com.scrop.knowledge_center_service.model.resource.ResourceUploadDto;
import com.scrop.knowledge_center_service.model.patch.ResourceUploadPatchDto;

import java.util.UUID;

public interface KnowledgeResourceService {
    UUID upload(ResourceUploadDto dto, String tutorId);
    void update(ResourceUploadPatchDto dto, String tutorId);
}

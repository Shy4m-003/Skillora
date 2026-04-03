package com.scrop.knowledge_center_service.service;

import java.util.UUID;

public interface ModuleKnowledgeService {
    void attachAssessment(String moduleId, UUID assessmentId);
    void cleanupAssessment(String assessmentId);
    void deleteModule(String moduleId);
}

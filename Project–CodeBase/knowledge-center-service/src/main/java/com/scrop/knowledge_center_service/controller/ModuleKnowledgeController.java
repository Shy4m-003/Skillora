package com.scrop.knowledge_center_service.controller;

import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;
import com.scrop.knowledge_center_service.service.impl.AssessmentServiceImpl;
import com.scrop.knowledge_center_service.service.impl.ModuleKnowledgeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/knowledge/modules")
public class ModuleKnowledgeController {
    @Autowired
    private ModuleKnowledgeServiceImpl service;
    @Autowired
    private AssessmentServiceImpl assessmentService;

    @PostMapping("/map-assessment/{moduleId}/{assessmentId}")
    public void postAssessment(@PathVariable UUID assessmentId, @PathVariable String moduleId){
        service.attachAssessment(moduleId, assessmentId);
    }
    @DeleteMapping("/{moduleId}")
    public void deleteLesson(@PathVariable String moduleId){
        service.deleteModule(moduleId);
    }
    @DeleteMapping("/delete-assessment/{assessmentId}")
    public void deleteAssessment( @PathVariable String assessmentId){
        service.cleanupAssessment(assessmentId);
    }
}

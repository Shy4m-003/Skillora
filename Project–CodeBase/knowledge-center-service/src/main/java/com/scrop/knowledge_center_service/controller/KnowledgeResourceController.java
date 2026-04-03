package com.scrop.knowledge_center_service.controller;

import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;
import com.scrop.knowledge_center_service.model.resource.ResourceUploadDto;
import com.scrop.knowledge_center_service.model.patch.ResourceUploadPatchDto;
import com.scrop.knowledge_center_service.service.AssessmentService;
import com.scrop.knowledge_center_service.service.KnowledgeResourceService;
import com.scrop.knowledge_center_service.service.impl.AssessmentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/knowledge/resources")
public class KnowledgeResourceController {

    @Autowired
    private KnowledgeResourceService service;
    @Autowired
    private AssessmentServiceImpl assessmentService;

    @PostMapping("/post-content")
    public UUID upload(@RequestBody ResourceUploadDto dto,
                       @RequestHeader("Tutor-Id") String tutorId) {
        return service.upload(dto,tutorId);
    }
    @PatchMapping("/{tutorId}")
    public void patch(@RequestBody ResourceUploadPatchDto dto,
                      @PathVariable String tutorId){
        service.update(dto,tutorId);

    }

    @PostMapping("/post-assessment")
    public UUID uploadAssessment(@RequestBody AssessmentMetadataDTO dto){
        return assessmentService.upload(dto);
    }
}

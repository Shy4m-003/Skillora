package com.scrop.knowledge_center_service.controller;

import com.scrop.knowledge_center_service.model.patch.LessonMapDeleteDto;
import com.scrop.knowledge_center_service.model.content_mapping.LessonMappingDto;
import com.scrop.knowledge_center_service.model.resource.AssessmentMetadataDTO;
import com.scrop.knowledge_center_service.service.KnowledgeResourceService;
import com.scrop.knowledge_center_service.service.LessonKnowledgeService;
import com.scrop.knowledge_center_service.service.impl.AssessmentServiceImpl;
import com.scrop.knowledge_center_service.service.impl.KnowledgeResourceServiceImpl;
import org.aspectj.lang.annotation.DeclareWarning;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/knowledge/lessons")
public class LessonKnowledgeController {
    @Autowired
    private LessonKnowledgeService service;

    @PostMapping
    public void attach(@RequestBody LessonMappingDto dto) {
        service.attachResource(dto);
    }
    @DeleteMapping("/{tutorId}")
    public void delete(@RequestBody LessonMapDeleteDto dto,@PathVariable String tutorId){
        service.removeResource(dto,tutorId);
    }
    @PostMapping("upload-assessments/{lessonId}/{assessmentId}")
    public void attachAssessment(@PathVariable UUID assessmentId, @PathVariable String lessonId){
        service.attachAssessment(lessonId, assessmentId);
    }

    @GetMapping("/{lessonId}/duration")
    public Integer getLessonDuration(@PathVariable String lessonId) {
        return service.getLessonDuration(lessonId);
    }

    @DeleteMapping("/{lessonId}")
    public void deleteLesson(@PathVariable String lessonId){
        service.deleteLesson(lessonId);
    }
    @DeleteMapping("/delete-assessment/{assessmentId}")
    public void deleteAssessment( @PathVariable String assessmentId){
        service.cleanupAssessment(assessmentId);
    }


}

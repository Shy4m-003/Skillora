package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.analytics.ModuleKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.assessment.AssessmentMetadataEntity;
import com.scrop.knowledge_center_service.entity.mapping.ModuleAssessmentMapEntity;
import com.scrop.knowledge_center_service.exceptions.ResourceNotFoundException;
import com.scrop.knowledge_center_service.repository.analytics.CourseKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.LessonKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.ModuleKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.assessment.AssessmentResourceRepository;
import com.scrop.knowledge_center_service.repository.mapper.LessonResourceMapRepository;
import com.scrop.knowledge_center_service.repository.mapper.ModuleAssessmentMapRepository;
import com.scrop.knowledge_center_service.service.ModuleKnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ModuleKnowledgeServiceImpl implements ModuleKnowledgeService {

    @Autowired
    private ModuleAssessmentMapRepository moduleAssessmentMapRepository;
    @Autowired
    private AssessmentResourceRepository assessmentResourceRepository;
    @Autowired
    private ModuleKnowledgeRepository moduleKnowledgeRepository;
    @Autowired
    private CourseKnowledgeRepository courseKnowledgeRepository;
    @Autowired
    private LessonKnowledgeRepository lessonKnowledgeRepository;
    @Autowired
    private LessonResourceMapRepository lessonResourceMapRepository;

    @Override
    @Transactional
    public void attachAssessment(String moduleId, UUID assessmentId) {

        AssessmentMetadataEntity meta = assessmentResourceRepository.findById(assessmentId)
                      .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));
        ModuleKnowledgeEntity module = moduleKnowledgeRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        ModuleAssessmentMapEntity assessmentMap = new ModuleAssessmentMapEntity();
        assessmentMap.setId(UUID.randomUUID());
        assessmentMap.setModuleId(moduleId);
        assessmentMap.setAssessmentId(assessmentId);
        moduleAssessmentMapRepository.save(assessmentMap);
        int delta = meta.getDurationSeconds();
        moduleKnowledgeRepository.incrementAssessmentDuration(moduleId,delta);
        courseKnowledgeRepository.increment(module.getCourseId(),delta);
    }

    @Override
    @Transactional
    public void cleanupAssessment(String assessmentId) {
        AssessmentMetadataEntity meta = assessmentResourceRepository.findByAssessmentId(assessmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));
        UUID dbId = meta.getId();
        List<ModuleAssessmentMapEntity> maps = moduleAssessmentMapRepository.findByAssessmentId(dbId);
        int delta = meta.getDurationSeconds() == null ? 0 : meta.getDurationSeconds();
        for (ModuleAssessmentMapEntity map : maps){
            ModuleKnowledgeEntity module = moduleKnowledgeRepository.findById(map.getModuleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
            moduleAssessmentMapRepository.delete(map);
            moduleKnowledgeRepository.decrementAssessmentDuration(map.getModuleId(), delta);
            courseKnowledgeRepository.decrement(module.getCourseId(),delta);

        }
    }
    @Transactional
    @Override
    public void deleteModule(String moduleId) {
        ModuleKnowledgeEntity module = moduleKnowledgeRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        List<LessonKnowledgeEntity> lessons = lessonKnowledgeRepository.findAllByModuleId(moduleId);

        for (LessonKnowledgeEntity lesson : lessons) {
            lessonKnowledgeRepository.delete(lesson);
        }
        int delta = module.getTotalDurationSeconds();
        courseKnowledgeRepository.decrement(module.getCourseId(),delta);
        moduleKnowledgeRepository.delete(module);
    }
}

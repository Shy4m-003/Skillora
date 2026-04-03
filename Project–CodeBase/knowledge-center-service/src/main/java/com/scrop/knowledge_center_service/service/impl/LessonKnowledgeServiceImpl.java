package com.scrop.knowledge_center_service.service.impl;

import com.scrop.knowledge_center_service.entity.assessment.AssessmentMetadataEntity;
import com.scrop.knowledge_center_service.entity.mapping.LessonAssessmentMapEntity;
import com.scrop.knowledge_center_service.entity.resource.KnowledgeResourceEntity;
import com.scrop.knowledge_center_service.entity.analytics.LessonKnowledgeEntity;
import com.scrop.knowledge_center_service.entity.mapping.LessonResourceMapEntity;
import com.scrop.knowledge_center_service.exceptions.ResourceNotFoundException;
import com.scrop.knowledge_center_service.exceptions.UnauthorizedActionException;
import com.scrop.knowledge_center_service.repository.analytics.CourseKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.analytics.ModuleKnowledgeRepository;
import com.scrop.knowledge_center_service.repository.assessment.AssessmentResourceRepository;
import com.scrop.knowledge_center_service.repository.mapper.LessonAssessmentMapRepository;
import com.scrop.knowledge_center_service.repository.mapper.LessonResourceMapRepository;
import com.scrop.knowledge_center_service.model.patch.LessonMapDeleteDto;
import com.scrop.knowledge_center_service.model.content_mapping.LessonMappingDto;
import com.scrop.knowledge_center_service.repository.resource.KnowledgeResourceRepository;
import com.scrop.knowledge_center_service.repository.analytics.LessonKnowledgeRepository;
import com.scrop.knowledge_center_service.service.LessonKnowledgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class LessonKnowledgeServiceImpl implements LessonKnowledgeService {

    @Autowired
    private LessonKnowledgeRepository lessonRepo;
    @Autowired
    private LessonResourceMapRepository mapRepo;
    @Autowired
    private KnowledgeResourceRepository resourceRepo;
    @Autowired
    private LessonAssessmentMapRepository lessonAssessmentMapRepository;
    @Autowired
    private AssessmentResourceRepository assessmentResourceRepository;
    @Autowired
    private ModuleKnowledgeRepository moduleRepo;
    @Autowired
    private CourseKnowledgeRepository courseRepo;

    @Override
    @Transactional
    public void attachResource(LessonMappingDto dto) {

        KnowledgeResourceEntity resource = resourceRepo.findById(dto.getResourceId())
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));

        LessonKnowledgeEntity lesson = lessonRepo.findById(dto.getLessonId())
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        LessonResourceMapEntity map = new LessonResourceMapEntity();
        map.setId(UUID.randomUUID());
        map.setLessonId(dto.getLessonId());
        map.setResourceId(dto.getResourceId());

        Integer max = mapRepo.findMaxOrderByLessonId(dto.getLessonId());
        map.setDisplayOrder(max == null ? 1000 : max + 1000);
        mapRepo.save(map);

        int delta = resource.getDurationSeconds();

        lessonRepo.incrementStream(dto.getLessonId(), delta);
        moduleRepo.increment(lesson.getModuleId(), delta);
        courseRepo.increment(lesson.getCourseId(), delta);
    }


    @Override
    @Transactional
    public void removeResource(LessonMapDeleteDto dto, String tutorId) {

        LessonResourceMapEntity map = mapRepo.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Map not found"));

        KnowledgeResourceEntity resource = resourceRepo.findById(map.getResourceId())
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));

        if (!resource.getTutorId().equals(tutorId))
            throw new UnauthorizedActionException("Only owner can delete");

        LessonKnowledgeEntity lesson = lessonRepo.findById(dto.getLessonId())
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        int delta = resource.getDurationSeconds();

        lessonRepo.decrementStream(dto.getLessonId(), delta);
        moduleRepo.decrement(lesson.getModuleId(), delta);
        courseRepo.decrement(lesson.getCourseId(), delta);

        mapRepo.delete(map);
        resourceRepo.delete(resource);
    }

    @Override
    @Transactional
    public void attachAssessment(String lessonId, UUID assessmentId) {

        AssessmentMetadataEntity meta = assessmentResourceRepository.findById(assessmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));

        LessonKnowledgeEntity lesson = lessonRepo.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        LessonAssessmentMapEntity map = new LessonAssessmentMapEntity();
        map.setId(UUID.randomUUID());
        map.setLessonId(lessonId);
        map.setAssessmentId(assessmentId);
        lessonAssessmentMapRepository.save(map);

        int delta = meta.getDurationSeconds();

        lessonRepo.incrementAssessment(lessonId, delta);
        moduleRepo.increment(lesson.getModuleId(), delta);
        courseRepo.increment(lesson.getCourseId(), delta);
    }

    @Override
    @Transactional
    public void cleanupAssessment(String mongoAssessmentId) {

        AssessmentMetadataEntity meta = assessmentResourceRepository.findByAssessmentId(mongoAssessmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));
        UUID dbId = meta.getId();

        List<LessonAssessmentMapEntity> maps =
                lessonAssessmentMapRepository.findByAssessmentId(dbId);

        int delta = meta.getDurationSeconds() == null ? 0 : meta.getDurationSeconds();

        for (LessonAssessmentMapEntity map : maps) {

            LessonKnowledgeEntity lesson = lessonRepo.findById(map.getLessonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

            lessonAssessmentMapRepository.delete(map);

            lessonRepo.decrementAssessment(map.getLessonId(), delta);
            moduleRepo.decrement(lesson.getModuleId(), delta);
            courseRepo.decrement(lesson.getCourseId(), delta);
        }

    }

    @Override
    @Transactional
    public void deleteLesson(String lessonId) {

        LessonKnowledgeEntity l = lessonRepo.findById(lessonId).orElseThrow();
        int delta = l.getTotalDurationSeconds();

        moduleRepo.decrement(l.getModuleId(), delta);
        courseRepo.decrement(l.getCourseId(), delta);

        lessonRepo.delete(l);
    }
    @Override
    public Integer getLessonDuration(String lessonId){
        LessonKnowledgeEntity lessonKnowledgeEntity = lessonRepo.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));
        return lessonKnowledgeEntity.getTotalDurationSeconds();
    }

}

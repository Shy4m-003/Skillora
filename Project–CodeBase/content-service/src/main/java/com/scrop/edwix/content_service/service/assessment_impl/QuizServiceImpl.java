package com.scrop.edwix.content_service.service.assessment_impl;

import com.scrop.edwix.content_service.converter.QuizConverter;
import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.enums.PatchAction;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.exceptions.UnauthorizedActionException;
import com.scrop.edwix.content_service.model.assessment.QuizDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.QuizPatchDto;
import com.scrop.edwix.content_service.repository.CourseRepository;
import com.scrop.edwix.content_service.repository.ModuleRepository;
import com.scrop.edwix.content_service.repository.QuizRepository;
import com.scrop.edwix.content_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizRepository repository;
    @Autowired
    private QuizConverter converter;
    @Autowired
    private CourseRepository courseRepository;


    @Override
    public QuizEntity addQuiz(String tutorId,QuizDto dto) {
        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }


        ModuleEntity module = course.getModules().stream()
                .filter(m -> m.getModuleId().equals(dto.getModuleId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        QuizEntity entity = converter.toEntity(dto);
        QuizEntity savedQuiz = repository.save(entity);
        if (entity.getQuestions() != null) {
            entity.getQuestions().forEach(q ->
                    q.setId(UUID.randomUUID().toString()));
        }
        if(module.getQuizIds() == null){
            module.setQuizIds(new ArrayList<>());
        }
        module.getQuizIds().add(savedQuiz.getId());
        courseRepository.save(course);
        return repository.save(savedQuiz);
    }

    @Override
    public QuizEntity patchQuiz(String courseId, QuizPatchDto patch) {

        QuizEntity entity = repository.findById(patch.getQuizId())
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        if (!entity.getCourseId().equals(courseId)) {
            throw new UnauthorizedActionException("Course mismatch");
        }

        if (patch.getAction() == PatchAction.REMOVE) {
            repository.delete(entity);
            return entity;
        }

        converter.applyPatch(entity, patch);
        return repository.save(entity);
    }

    @Override
    public QuizEntity fetchQuiz(String quizId) {
        return repository.findById(quizId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));
    }
    @Override
    public List<QuizEntity> getQuizzesByModule(String moduleId){
        if (moduleId == null || moduleId.isBlank()) {
            throw new IllegalArgumentException("ModuleId cannot be null or empty");
        }

        return repository.findByModuleId(moduleId);
    }

}

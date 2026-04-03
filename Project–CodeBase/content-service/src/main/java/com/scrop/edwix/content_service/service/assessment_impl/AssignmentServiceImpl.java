package com.scrop.edwix.content_service.service.assessment_impl;

import com.scrop.edwix.content_service.converter.AssignmentConverter;
import com.scrop.edwix.content_service.entity.assessments.AssignmentEntity;
import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.enums.PatchAction;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.exceptions.UnauthorizedActionException;
import com.scrop.edwix.content_service.model.assessment.AssignmentDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.AssignmentPatchDto;
import com.scrop.edwix.content_service.repository.AssignmentRepository;
import com.scrop.edwix.content_service.repository.CourseRepository;
import com.scrop.edwix.content_service.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;
@Service
public class AssignmentServiceImpl implements AssignmentService {

    @Autowired
    private AssignmentRepository repository;
    @Autowired
    private AssignmentConverter converter;
    @Autowired
    private CourseRepository courseRepository;

    @Override
    public AssignmentEntity addAssignment(String tutorId,AssignmentDto dto) {
        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }


        ModuleEntity module = course.getModules().stream()
                .filter(m -> m.getModuleId().equals(dto.getModuleId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        AssignmentEntity entity = converter.toEntity(dto);
        AssignmentEntity savedEntity = repository.save(entity);
        if(module.getAssignmentIds() == null){
            module.setAssignmentIds(new ArrayList<>());
        }
        module.getAssignmentIds().add(savedEntity.getId());
        courseRepository.save(course);
        return repository.save(entity);
    }

    @Override
    public AssignmentEntity patchAssignment(String courseId, AssignmentPatchDto patch) {

        if (patch.getAction() == PatchAction.ADD) {
            throw new UnsupportedOperationException("Use addAssignment()");
        }

        AssignmentEntity entity = repository.findById(patch.getAssignmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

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
}

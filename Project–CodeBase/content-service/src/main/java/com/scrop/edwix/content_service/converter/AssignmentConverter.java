package com.scrop.edwix.content_service.converter;

import com.scrop.edwix.content_service.entity.assessments.AssignmentEntity;
import com.scrop.edwix.content_service.model.assessment.AssignmentDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.AssignmentPatchDto;
import org.springframework.stereotype.Component;

@Component
public class AssignmentConverter {
    public AssignmentEntity toEntity(AssignmentDto dto) {
        AssignmentEntity entity = new AssignmentEntity();
        entity.setCourseId(dto.getCourseId());
        entity.setModuleId(dto.getModuleId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setDueDate(dto.getDueDate());
        entity.setMaxMarks(dto.getMaxMarks());
        return entity;
    }

    public void applyPatch(AssignmentEntity entity, AssignmentPatchDto patch) {
        if (patch.getTitle() != null)
            entity.setTitle(patch.getTitle());

        if (patch.getDescription() != null)
            entity.setDescription(patch.getDescription());

        if (patch.getDueDate() != null)
            entity.setDueDate(patch.getDueDate());

        if (patch.getMaxMarks() != null)
            entity.setMaxMarks(patch.getMaxMarks());
    }
}

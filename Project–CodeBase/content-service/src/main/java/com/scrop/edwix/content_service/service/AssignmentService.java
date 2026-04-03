package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.assessments.AssignmentEntity;
import com.scrop.edwix.content_service.model.assessment.AssignmentDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.AssignmentPatchDto;

public interface AssignmentService {
    public AssignmentEntity addAssignment(String tutorId,AssignmentDto dto);
    public AssignmentEntity patchAssignment(String courseId, AssignmentPatchDto patch);

}

package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.assessments.AssignmentEntity;
import com.scrop.edwix.content_service.model.assessment.AssignmentDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.AssignmentPatchDto;
import com.scrop.edwix.content_service.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses/{tutorId}/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final AssignmentService assignmentService;

    @PostMapping
    public ResponseEntity<AssignmentEntity> addAssignment(
            @PathVariable String tutorId,
            @RequestBody AssignmentDto dto) {

        return ResponseEntity.ok(assignmentService.addAssignment(tutorId,dto));
    }

    @PatchMapping
    public ResponseEntity<AssignmentEntity> patchAssignment(
            @PathVariable String tutorId,
            @RequestBody AssignmentPatchDto patchDto) {

        return ResponseEntity.ok(
                assignmentService.patchAssignment(tutorId, patchDto)
        );
    }
}

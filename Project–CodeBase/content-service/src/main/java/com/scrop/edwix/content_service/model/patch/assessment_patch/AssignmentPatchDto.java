package com.scrop.edwix.content_service.model.patch.assessment_patch;

import com.scrop.edwix.content_service.enums.PatchAction;
import lombok.Data;

import java.time.Instant;

@Data
public class AssignmentPatchDto {
    private PatchAction action;

    private String assignmentId; // required for UPDATE / REMOVE

    private String title;
    private String description;
    private Instant dueDate;
    private Integer maxMarks;
}


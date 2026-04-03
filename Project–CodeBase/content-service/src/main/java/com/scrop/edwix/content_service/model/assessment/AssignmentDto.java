package com.scrop.edwix.content_service.model.assessment;

import lombok.Data;

import java.time.Instant;


@Data
public class AssignmentDto {

    private String courseId;
    private String moduleId;

    private String title;
    private String description;

    private Instant dueDate;
    private int maxMarks;
}

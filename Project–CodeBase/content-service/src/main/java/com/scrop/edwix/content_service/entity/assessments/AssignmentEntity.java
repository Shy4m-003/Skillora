package com.scrop.edwix.content_service.entity.assessments;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "assignments")
@Data
public class AssignmentEntity {

    @Id
    private String id;

    private String courseId;
    private String moduleId;

    private String title;
    private String description;

    private Instant dueDate;
    private int maxMarks;
}


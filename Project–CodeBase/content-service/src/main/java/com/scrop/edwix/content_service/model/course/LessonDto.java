package com.scrop.edwix.content_service.model.course;


import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.List;

@Data
public class LessonDto {
    @Id
    private String id;

    private String courseId;
    private String moduleId;

    private String title;
    private String content;
    private List<ExternalResource> resources;
}

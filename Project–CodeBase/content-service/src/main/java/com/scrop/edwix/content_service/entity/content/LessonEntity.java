package com.scrop.edwix.content_service.entity.content;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@Document(collection = "lessons")
public class LessonEntity {
    @Id
    private String id;

    private String courseId;
    private String moduleId;

    private String title;
    private String content;       // notes or markdown
    private List<ExternalResourceEntity> resources;
}

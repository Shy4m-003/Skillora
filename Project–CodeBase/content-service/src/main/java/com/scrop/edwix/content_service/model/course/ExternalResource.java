package com.scrop.edwix.content_service.model.course;

import lombok.Data;

@Data
public class ExternalResource {
    private String type;      // VIDEO | BLOG | REPO | DOC | PODCAST
    private String title;
    private String url;
    private String source;    // Youtube, Medium, GitHub
    private int order;
}

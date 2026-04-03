package com.scrop.edwix.content_service.entity.content;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class ExternalResourceEntity {
    private String type;      // VIDEO | BLOG | REPO | DOC | PODCAST
    private String title;
    private String url;
    private String source;    // Youtube, Medium, GitHub
    private int order;
}

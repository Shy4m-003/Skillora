package com.scrop.edwix.content_service.entity.content;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "skills")
@Data
public class Skills {
    @Id
    private String id;
    private String name;
    private String description;

}

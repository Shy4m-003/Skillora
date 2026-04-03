package com.scrop.edwix.userprofile_service.entity.learningcontext;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "skills")
@Data
public class Skill {

    @Id
    private String id;
    private String name;
    private String description;
    private String quizLink;
}

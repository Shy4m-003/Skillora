package com.scrop.edwix.content_service.entity.content;



import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "domains")
@Data
public class Domain {
    @Id
    private String id;
    private String name;
    private DomainDescription description;
    private List<DomainSkill> skills;
}

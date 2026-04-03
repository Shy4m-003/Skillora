package com.scrop.edwix.content_service.entity.tutor;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "tutors")
@Data
public class TutorEntity {
    @Id
    private String id;

    private String name;
    private String email;
    private String bio;

    // reputation / authority
    private TutorReputation reputation;

    private Instant createdAt;
    private Instant updatedAt;
}

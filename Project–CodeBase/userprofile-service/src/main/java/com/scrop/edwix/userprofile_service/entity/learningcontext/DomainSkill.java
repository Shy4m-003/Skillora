package com.scrop.edwix.userprofile_service.entity.learningcontext;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class DomainSkill {
    private String skillName;        // e.g., Java, Spring Boot
    private CurrentLevel skillLevel;   // BEGINNER, MODERATE, EXCELLENT
    private Integer creditsAcquired; // tracks mastery
    private String domain;
}

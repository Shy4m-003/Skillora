package com.scrop.edwix.userprofile_service.model.learning_context;

import com.scrop.edwix.userprofile_service.entity.learningcontext.CurrentLevel;
import lombok.Data;

@Data
public class DomainSkillDTO {
    private String skillName;        // e.g., Java, Spring Boot, React
    private CurrentLevel skillLevel;   // BEGINNER, MODERATE, EXCELLENT
    private Integer creditsAcquired; // optional, tracks mastery
    private String domain;
}

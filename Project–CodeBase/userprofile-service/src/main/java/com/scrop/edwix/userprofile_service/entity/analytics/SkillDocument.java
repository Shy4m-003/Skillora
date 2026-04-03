package com.scrop.edwix.userprofile_service.entity.analytics;

import com.scrop.edwix.userprofile_service.entity.learningcontext.CurrentLevel;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "skill_table")
@Data
public class SkillDocument {
    @Id
    @GeneratedValue(
            strategy = GenerationType.AUTO
    )
        private String id;
        private Long userCredentialId;
        private String skillName;
        private String domain;
        private CurrentLevel skillLevel;
        private Integer creditsAcquired;
        private LocalDateTime acquiredAt;
        private LocalDateTime lastUpdated;
}

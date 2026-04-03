package com.scrop.edwix.userprofile_service.model.learning_context;

import com.scrop.edwix.userprofile_service.entity.learningcontext.CurrentLevel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserSkillProgressDto {
    private String skillId;
    private Integer marks;
    private CurrentLevel level;
    private LocalDateTime evaluatedAt;
}

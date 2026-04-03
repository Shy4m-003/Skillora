package com.scrop.edwix.userprofile_service.entity.learningcontext;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserSkillProgress {
    private String skillId;
    private Integer marks;
    private CurrentLevel level;
    private LocalDateTime evaluatedAt;
}

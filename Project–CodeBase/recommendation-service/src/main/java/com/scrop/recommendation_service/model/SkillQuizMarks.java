package com.scrop.recommendation_service.model;

import com.scrop.recommendation_service.enums.CurrentLevel;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SkillQuizMarks {
    private Long userId;
    private String skillId;
    private Integer marks;
    private CurrentLevel level;
    private LocalDateTime evaluatedAt;
}

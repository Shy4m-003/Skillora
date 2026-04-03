package com.scrop.evaluation_microservice.entitty;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


import java.time.LocalDateTime;

@Entity
@Table(name = "user_skill_quiz_marks")
@Data
public class SkillQuizMarks {
    @Id
    private Long userId;
    private String skillId;
    private Integer marks;
    private CurrentLevel level;
    private LocalDateTime evaluatedAt;
}

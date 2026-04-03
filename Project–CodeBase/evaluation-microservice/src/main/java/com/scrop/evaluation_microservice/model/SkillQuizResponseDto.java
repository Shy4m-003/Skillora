package com.scrop.evaluation_microservice.model;

import com.scrop.evaluation_microservice.entitty.CurrentLevel;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SkillQuizResponseDto {
    private Integer marks;
    private CurrentLevel level;
}

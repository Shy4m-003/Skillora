package com.scrop.recommendation_service.model;

import lombok.Data;

import java.util.List;

@Data
public class SkillSelectionRequestDTO {
    private List<String> skillIds;
}

package com.scrop.recommendation_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RecommendedDomainDTO {
    private String domainId;
    private String name;
    private int score;
}

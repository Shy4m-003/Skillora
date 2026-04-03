package com.scrop.recommendation_service.service.rule;

import com.scrop.recommendation_service.model.RecommendedCoursesDTO;
import com.scrop.recommendation_service.model.RecommendedDomainDTO;

import java.util.List;

public interface RecommendationService {
    List<RecommendedDomainDTO> recommendDomains(List<String> skillIds);
    List<RecommendedCoursesDTO> recommendCourse(Long userId);
}


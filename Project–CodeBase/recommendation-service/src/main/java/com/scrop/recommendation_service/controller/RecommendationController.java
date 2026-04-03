package com.scrop.recommendation_service.controller;

import com.scrop.recommendation_service.model.RecommendedCoursesDTO;
import com.scrop.recommendation_service.model.RecommendedDomainDTO;
import com.scrop.recommendation_service.model.SkillSelectionRequestDTO;
import com.scrop.recommendation_service.service.rule.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommend")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/domains")
    public List<RecommendedDomainDTO> recommendDomains(
            @RequestBody SkillSelectionRequestDTO request
    ) {

        return recommendationService.recommendDomains(request.getSkillIds());

    }
    @GetMapping("/courses/{userId}")
    public List<RecommendedCoursesDTO> recommendCourse(@PathVariable Long userId){
        return recommendationService.recommendCourse(userId);
    }
}

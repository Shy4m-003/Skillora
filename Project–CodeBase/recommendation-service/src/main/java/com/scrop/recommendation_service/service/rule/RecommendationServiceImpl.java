package com.scrop.recommendation_service.service.rule;

import com.scrop.recommendation_service.client.ContentServiceClient;
import com.scrop.recommendation_service.client.EvaluationServiceClient;
import com.scrop.recommendation_service.enums.CourseLevel;
import com.scrop.recommendation_service.enums.CurrentLevel;
import com.scrop.recommendation_service.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl implements RecommendationService{

    private final ContentServiceClient contentServiceClient;
    private final EvaluationServiceClient evaluationServiceClient;
    @Override
    public List<RecommendedDomainDTO> recommendDomains(List<String> skillIds) {
        List<Domain> domains = contentServiceClient.getAllDomains();

        List<RecommendedDomainDTO> results = new ArrayList<>();

        for (Domain domain : domains) {

            int score = 0;

            for (DomainSkill skill : domain.getSkills()) {

                if (skillIds.contains(skill.getSkillId())) {
                    score += skill.getImportance();
                }

            }

            if (score > 0) {
                results.add(new RecommendedDomainDTO(
                        domain.getId(),
                        domain.getName(),
                        score
                ));
            }

        }

        results.sort((a, b) -> b.getScore() - a.getScore());

        return results;
    }

    @Override
    public List<RecommendedCoursesDTO> recommendCourse(Long userId) {
        SkillQuizMarks quizMarks = evaluationServiceClient.getQuizById(userId);

        if (quizMarks == null || quizMarks.getLevel() == null) {
            throw new RuntimeException("User quiz level not found");
        }

        // 2. Convert skill level -> course difficulty
        CourseLevel courseLevel = mapLevel(quizMarks.getLevel());

        // 3. Fetch courses from course service
        List<RecommendedCoursesDTO> courses =
                contentServiceClient.getTopCoursesByLevel(courseLevel);

        // 4. Sort by ranking (optional but good)
        return courses.stream()
                .sorted(Comparator.comparingDouble(RecommendedCoursesDTO::getFinalRank).reversed())
                .toList();
    }
    private CourseLevel mapLevel(CurrentLevel level) {

        switch (level) {
            case BEGINNER:
                return CourseLevel.EASY;

            case INTERMEDIATE:
                return CourseLevel.MEDIUM;

            case ADVANCED:
                return CourseLevel.DIFFICULT;

            default:
                throw new IllegalArgumentException("Unknown level: " + level);
        }
    }
}

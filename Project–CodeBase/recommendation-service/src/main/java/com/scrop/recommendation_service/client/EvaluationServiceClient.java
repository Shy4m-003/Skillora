package com.scrop.recommendation_service.client;

import com.scrop.recommendation_service.model.SkillQuizMarks;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "es-service", url = "http://localhost:8084")
public interface EvaluationServiceClient {
    @GetMapping("/api/skill-quiz/user/{userId}")
    SkillQuizMarks getQuizById(@PathVariable("userId") Long userId);

}

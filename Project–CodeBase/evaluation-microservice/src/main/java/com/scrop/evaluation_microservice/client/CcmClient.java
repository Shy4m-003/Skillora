package com.scrop.evaluation_microservice.client;


import com.scrop.evaluation_microservice.model.QuizEntity;
import com.scrop.evaluation_microservice.model.SkillQuizEntity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ccm-service", url = "http://localhost:8082/api")
public interface CcmClient {
    @GetMapping("/courses/quiz/{quizId}")
    QuizEntity getQuiz(@PathVariable String quizId);
    @GetMapping("/module/{moduleId}")
    List<QuizEntity> getQuizzesByModule(@PathVariable String moduleId);
    @GetMapping("/skills/quiz-answers/{quizId}")
    SkillQuizEntity getSkillQuiz(@PathVariable String quizId);
}

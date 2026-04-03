package com.scrop.evaluation_microservice.controller;

import com.scrop.evaluation_microservice.entitty.SkillQuizMarks;
import com.scrop.evaluation_microservice.model.SkillQuizResponseDto;
import com.scrop.evaluation_microservice.model.SkillQuizSubmissionRequest;
import com.scrop.evaluation_microservice.service.SkillQuizEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/skill-quiz")
@RequiredArgsConstructor
public class SkillQuizController {
    private final SkillQuizEvaluationService skillQuizService;
    @PostMapping("/submit")
    public ResponseEntity<SkillQuizResponseDto> submitQuiz(
            @RequestBody SkillQuizSubmissionRequest request) {

        SkillQuizResponseDto result = skillQuizService.submitQuiz(request);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<SkillQuizMarks> getUserQuizProgress(
            @PathVariable Long userId) {
        return ResponseEntity.ok(skillQuizService.fetchQuizById(userId));
    }
}

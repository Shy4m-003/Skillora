package com.scrop.evaluation_microservice.controller;

import com.scrop.evaluation_microservice.model.ModuleQuizResult;
import com.scrop.evaluation_microservice.model.QuizSubmissionRequest;
import com.scrop.evaluation_microservice.model.QuizSubmissionResponse;
import com.scrop.evaluation_microservice.service.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/evaluation")
@RequiredArgsConstructor
public class EvaluationController {
    private final EvaluationService service;

    @PostMapping("/submit")
    public ResponseEntity<QuizSubmissionResponse> submit(
            @RequestBody QuizSubmissionRequest request) {

        return ResponseEntity.ok(service.submitQuiz(request));
    }
    @GetMapping("/module-result")
    public ResponseEntity<ModuleQuizResult> getModuleResult(
            @RequestParam UUID enrollmentId,
            @RequestParam String moduleId) {

        return ResponseEntity.ok(
                service.getModuleQuizResult(enrollmentId, moduleId)
        );
    }
}

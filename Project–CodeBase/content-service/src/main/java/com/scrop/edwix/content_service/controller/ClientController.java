package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import com.scrop.edwix.content_service.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courses/assessments")
@RequiredArgsConstructor
public class ClientController {
    private final QuizService quizService;

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<QuizEntity> fetchQuiz(@PathVariable String quizId){
        return ResponseEntity.ok(quizService.fetchQuiz(quizId));
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<QuizEntity>> getQuizzesByModule(
            @PathVariable String moduleId) {

        return ResponseEntity.ok(
                quizService.getQuizzesByModule(moduleId)
        );
    }

}

package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.assessments.QuizEntity;
import com.scrop.edwix.content_service.model.assessment.QuizDto;
import com.scrop.edwix.content_service.model.patch.assessment_patch.QuizPatchDto;
import com.scrop.edwix.content_service.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses/{tutorId}/quizzes")
@RequiredArgsConstructor
public class QuizController {
    private final QuizService quizService;

    @PostMapping
    public ResponseEntity<QuizEntity> addQuiz(
            @PathVariable String tutorId,
            @RequestBody QuizDto dto) {

        return ResponseEntity.ok(quizService.addQuiz(tutorId,dto));
    }

    @PatchMapping
    public ResponseEntity<QuizEntity> patchQuiz(
            @PathVariable String tutorId,
            @RequestBody QuizPatchDto patchDto) {

        return ResponseEntity.ok(
                quizService.patchQuiz(tutorId, patchDto)
        );
    }


}

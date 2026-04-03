package com.scrop.enrollment_microservice.controller;

import com.scrop.enrollment_microservice.model.DailyLearningActivityRequest;
import com.scrop.enrollment_microservice.service.DailyLearningService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enrollment/daily-activity")
@RequiredArgsConstructor
public class DailyLearningController {

    private final DailyLearningService dailyLearningService;

    @PostMapping
    public ResponseEntity<Void> recordActivity(
            @RequestBody DailyLearningActivityRequest request
    ) {
        dailyLearningService.recordLearning(request);
        return ResponseEntity.ok().build();
    }
}

package com.scrop.enrollment_microservice.controller;

import com.scrop.enrollment_microservice.model.LessonStreamEventRequest;
import com.scrop.enrollment_microservice.service.LessonStreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/enrollment/stream")
@RequiredArgsConstructor
public class LessonStreamController {

    private final LessonStreamService streamService;

    @PostMapping
    public ResponseEntity<Void> recordStream(
            @RequestBody LessonStreamEventRequest request
    ) {
        streamService.recordLessonStream(request);
        return ResponseEntity.ok().build();
    }
}

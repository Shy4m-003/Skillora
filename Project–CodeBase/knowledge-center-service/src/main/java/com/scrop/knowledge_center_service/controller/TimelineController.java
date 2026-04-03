package com.scrop.knowledge_center_service.controller;

import com.scrop.knowledge_center_service.model.timelines.CourseTimelineResponse;
import com.scrop.knowledge_center_service.service.impl.TimeLineServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/timeline")
@RequiredArgsConstructor
public class TimelineController {
    private final TimeLineServiceImpl timelineService;

    @GetMapping("/course/{courseId}")
    public ResponseEntity<CourseTimelineResponse> getTimeline(
            @PathVariable String courseId) {

        return ResponseEntity.ok(
                timelineService.getCourseTimeline(courseId)
        );
    }
}

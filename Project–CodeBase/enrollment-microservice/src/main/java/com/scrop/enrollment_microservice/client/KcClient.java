package com.scrop.enrollment_microservice.client;


import com.scrop.enrollment_microservice.model.CourseTimelineDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "kc-client", url = "http://localhost:8080")
public interface KcClient {
    @GetMapping("/api/timeline/course/{courseId}")
    CourseTimelineDto getCourseTimeline(@PathVariable String courseId);
}

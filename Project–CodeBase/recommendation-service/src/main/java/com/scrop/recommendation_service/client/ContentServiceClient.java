package com.scrop.recommendation_service.client;

import com.scrop.recommendation_service.enums.CourseLevel;
import com.scrop.recommendation_service.model.Domain;
import com.scrop.recommendation_service.model.RecommendedCoursesDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "ccm-service", url = "http://localhost:8082")
public interface ContentServiceClient {
    @GetMapping("/api/domains")
    List<Domain> getAllDomains();
    @GetMapping("/api/courses/recommendations")
    List<RecommendedCoursesDTO> getTopCoursesByLevel(@RequestParam CourseLevel level);
}

package com.scrop.enrollment_microservice.client;

import com.scrop.enrollment_microservice.model.CourseStructureDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ccm-client", url = "http://localhost:8082")
public interface CcmClient {
    @GetMapping("/api/courses/module-order/{courseId}")
    CourseStructureDto getModuleOrder(@PathVariable("courseId") String courseId);
}

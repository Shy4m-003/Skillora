package com.scrop.enrollment_microservice.client;

import com.scrop.enrollment_microservice.model.ModuleQuizResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@FeignClient(name = "evaluation-client", url = "http://localhost:8084")
public interface EvaluationClient {
    @GetMapping("/api/evaluation/module-result")
    ModuleQuizResult getModuleQuizResult(
            @RequestParam("enrollmentId") UUID enrollmentId,
            @RequestParam("moduleId") String moduleId
    );
}

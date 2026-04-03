package com.scrop.enrollment_microservice.controller;

import com.scrop.enrollment_microservice.entity.SkillProgress;
import com.scrop.enrollment_microservice.service.SkillProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/skill-progress")
public class SkillProgressController {

    @Autowired
    private SkillProgressService service;

    @GetMapping("/{userId}/{skillId}")
    public SkillProgress getProgress(
            @PathVariable Long userId,
            @PathVariable String skillId) {

        return service.getProgress(userId, skillId);
    }

    // Update progress status
    @PostMapping("/{userId}/{skillId}")
    public SkillProgress updateProgress(
            @PathVariable Long userId,
            @PathVariable String skillId,
            @RequestParam SkillProgress.ProgressStatus status) {

        return service.updateProgress(userId, skillId, status);
    }

}

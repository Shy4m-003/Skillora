package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.assessments.SkillQuizEntity;
import com.scrop.edwix.content_service.entity.content.Skills;
import com.scrop.edwix.content_service.model.SkillResponseDTO;
import com.scrop.edwix.content_service.model.assessment.SkillQuizDto;
import com.scrop.edwix.content_service.model.course.SkillDTO;
import com.scrop.edwix.content_service.service.SkillQuizService;
import com.scrop.edwix.content_service.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;
    private final SkillQuizService skillQuizService;

    @PostMapping
    public Skills createSkill(@RequestBody SkillDTO dto) {
        return skillService.createSkill(dto);
    }

    @GetMapping
    public List<SkillResponseDTO> getSkills() {
        return skillService.getAllSkills();
    }

    @PostMapping("/add-quiz")
        public void addSkillQuiz(@RequestBody SkillQuizDto dto){
            skillQuizService.addSkillQuiz(dto);
    }
    @GetMapping("/quiz/{skillId}")
    public ResponseEntity<SkillQuizEntity> getQuizBySkillId(@PathVariable String skillId) {

        SkillQuizEntity quiz = skillQuizService.getQuizBySkillId(skillId);

        return ResponseEntity.ok(quiz);
    }
    @GetMapping("/{skillId}")
    public ResponseEntity<Skills> getSkill(@PathVariable String skillId) {
        return ResponseEntity.ok(skillService.getSkills(skillId));
    }
    @GetMapping("/quiz-answers/{quizId}")
    public ResponseEntity<SkillQuizEntity> getQuiz(@PathVariable String quizId){
        return ResponseEntity.ok(skillQuizService.getQuiz(quizId));
    }

}

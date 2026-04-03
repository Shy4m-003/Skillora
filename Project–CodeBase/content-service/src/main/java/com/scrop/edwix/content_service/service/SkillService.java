package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.content.Skills;
import com.scrop.edwix.content_service.model.SkillResponseDTO;
import com.scrop.edwix.content_service.model.course.SkillDTO;

import java.util.List;

public interface SkillService {
    Skills createSkill(SkillDTO dto);
    List<SkillResponseDTO> getAllSkills();
    Skills getSkills(String skillId);
}

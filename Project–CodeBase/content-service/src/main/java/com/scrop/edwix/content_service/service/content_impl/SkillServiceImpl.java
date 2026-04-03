package com.scrop.edwix.content_service.service.content_impl;

import com.scrop.edwix.content_service.entity.content.Skills;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.model.SkillResponseDTO;
import com.scrop.edwix.content_service.model.course.SkillDTO;
import com.scrop.edwix.content_service.repository.SkillRepository;
import com.scrop.edwix.content_service.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    @Override
    public Skills createSkill(SkillDTO dto) {
        Skills skill = new Skills();
        skill.setName(dto.getName());
        skill.setDescription(dto.getDescription());

        return skillRepository.save(skill);
    }

    @Override
    public List<SkillResponseDTO> getAllSkills() {
        return skillRepository.findAll()
                .stream()
                .map(skill -> new SkillResponseDTO(
                        skill.getId(),
                        skill.getName(),
                        skill.getDescription()))
                .toList();
    }

    @Override
    public Skills getSkills(String skillId) {
        return skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Module not found"));
    }
}

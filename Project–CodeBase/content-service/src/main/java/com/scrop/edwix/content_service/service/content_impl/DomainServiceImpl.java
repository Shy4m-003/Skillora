package com.scrop.edwix.content_service.service.content_impl;

import com.scrop.edwix.content_service.entity.content.Domain;
import com.scrop.edwix.content_service.entity.content.DomainSkill;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.model.course.DomainCreateRequest;
import com.scrop.edwix.content_service.repository.DomainRepository;
import com.scrop.edwix.content_service.service.DomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class DomainServiceImpl implements DomainService {

    private final DomainRepository domainRepository;

    @Override
    public Domain createDomain(DomainCreateRequest request) {

        Domain domain = new Domain();
        domain.setName(request.getName());
        domain.setDescription(request.getDescription());

        List<DomainSkill> skills = request.getSkills()
                .stream()
                .map(dto -> {
                    DomainSkill skill = new DomainSkill();
                    skill.setSkillId(dto.getSkillId());
                    skill.setImportance(dto.getImportance());
                    return skill;
                })
                .toList();

        domain.setSkills(skills);

        return domainRepository.save(domain);
    }

    @Override
    public List<Domain> getAllDomains() {
        return domainRepository.findAll();
    }

    @Override
    public Domain fetchDomain(String id) {
        return domainRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Domain not found"));
    }
}

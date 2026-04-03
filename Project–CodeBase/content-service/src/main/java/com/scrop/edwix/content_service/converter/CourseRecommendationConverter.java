package com.scrop.edwix.content_service.converter;

import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.model.course.ModuleDto;
import com.scrop.edwix.content_service.model.response.CourseRecommendationDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
public class CourseRecommendationConverter {

    public CourseRecommendationDTO toDTO(CourseEntity entity) {

        CourseRecommendationDTO dto = new CourseRecommendationDTO();

        dto.setCourseId(entity.getCourseId());
        dto.setTitle(entity.getTitle());
        dto.setDomain(entity.getDomain());
        dto.setDescription(entity.getDescription());
        dto.setLanguage(entity.getLanguage());
        dto.setLevel(entity.getLevel());
        dto.setTags(entity.getTags());

        if (entity.getModules() != null && !entity.getModules().isEmpty()) {

            List<ModuleDto> modules = entity.getModules()
                    .stream()
                    .map(this::toModuleDto)
                    .toList();

            dto.setModules(modules);
        }

        dto.setFinalRank(
                entity.getRanking() != null
                        ? entity.getRanking().getFinalRank()
                        : 0.0
        );

        return dto;
    }

    public ModuleDto toModuleDto(ModuleEntity entity) {

        ModuleDto moduleDto = new ModuleDto();

        moduleDto.setModuleId(entity.getModuleId());
        moduleDto.setTitle(entity.getTitle());
        moduleDto.setDescription(entity.getDescription());
        moduleDto.setLessonIds(entity.getLessonIds());
        moduleDto.setQuizIds(entity.getQuizIds());
        moduleDto.setAssignmentIds(entity.getAssignmentIds());

        return moduleDto;
    }
}

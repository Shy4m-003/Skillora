package com.scrop.edwix.content_service.converter;

import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.enums.CourseStatus;
import com.scrop.edwix.content_service.model.course.CourseDto;
import com.scrop.edwix.content_service.model.course.ModuleDto;
import com.scrop.edwix.content_service.model.patch.course_patch.ModulePatchDto;
import com.scrop.edwix.content_service.model.response.CourseDtoResponse;
import com.scrop.edwix.content_service.model.response.ModuleIdResponseDto;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.*;

@Component
public class CourseConverter {

    public CourseEntity toEntity(CourseDto dto) {
        CourseEntity entity = new CourseEntity();

        entity.setTutorId(dto.getTutorId());
        entity.setTitle(dto.getTitle());
        entity.setDomain(dto.getDomain());
        entity.setDescription(dto.getDescription());
        entity.setLanguage(dto.getLanguage());
        entity.setLevel(dto.getLevel());
        entity.setTags(dto.getTags());

        entity.setStatus(CourseStatus.PUBLISHED);
        entity.setCreatedAt(Instant.now());
        entity.setUpdatedAt(Instant.now());

        if (dto.getModules() != null && !dto.getModules().isEmpty()) {
            List<ModuleEntity> modules = dto.getModules().stream()
                    .map(this::toModuleEntity)
                    .toList();
            entity.setModules(modules);
        } else {
            entity.setModules(new ArrayList<>());
        }

        return entity;

    }
    public CourseDtoResponse toDto(CourseEntity entity){
        CourseDtoResponse dto = new CourseDtoResponse();
        dto.setCourseId(entity.getCourseId());
        dto.setModules(entity.getModules().stream()
                .map(m -> new ModuleIdResponseDto(
                        m.getModuleId(),
                        m.getOrder()
                ))
                .toList());
        return dto;
    }

    public ModuleEntity toModuleEntity(ModuleDto dto) {
        ModuleEntity module = new ModuleEntity();
        module.setModuleId(UUID.randomUUID().toString());
        module.setTitle(dto.getTitle());
        module.setDescription(dto.getDescription());
        module.setLessonIds(normalizeIds(dto.getLessonIds()));
        module.setQuizIds(normalizeIds(dto.getQuizIds()));
        module.setAssignmentIds(normalizeIds(dto.getAssignmentIds()));
        return module;
    }

    public ModuleEntity toNewModuleEntity(ModulePatchDto dto) {
        ModuleEntity module = new ModuleEntity();
        module.setModuleId(UUID.randomUUID().toString());

        module.setTitle(dto.getTitle().trim());
        module.setDescription(dto.getDescription().trim());

        module.setLessonIds(normalizeIds(dto.getLessonIds()));
        module.setQuizIds(normalizeIds(dto.getQuizIds()));
        module.setAssignmentIds(normalizeIds(dto.getAssignmentIds()));

        return module;
    }

    private static List<String> normalizeIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        return ids.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .toList();
    }

}


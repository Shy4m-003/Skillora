package com.scrop.edwix.content_service.converter;

import com.scrop.edwix.content_service.entity.content.ExternalResourceEntity;
import com.scrop.edwix.content_service.entity.content.LessonEntity;
import com.scrop.edwix.content_service.model.course.ExternalResource;
import com.scrop.edwix.content_service.model.course.LessonDto;
import com.scrop.edwix.content_service.model.patch.course_patch.LessonPatchDto;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Component
public class LessonConverter {

    public LessonEntity toEntity(LessonDto dto) {
        LessonEntity entity = new LessonEntity();

        entity.setCourseId(dto.getCourseId());
        entity.setModuleId(dto.getModuleId());
        entity.setTitle(dto.getTitle().trim());
        entity.setContent(dto.getContent());
        entity.setResources(toResourceEntities(dto.getResources()));

        return entity;
    }

    public void applyPatch(LessonEntity lesson, LessonPatchDto patch) {

        if (patch.getTitle() != null) {
            lesson.setTitle(patch.getTitle().trim());
        }

        if (patch.getContent() != null) {
            lesson.setContent(patch.getContent());
        }

        if (patch.getResources() != null) {
            lesson.setResources(toResourceEntities(patch.getResources()));
        }
    }

    private List<ExternalResourceEntity> toResourceEntities(
            List<ExternalResource> resources) {

        if (resources == null || resources.isEmpty()) {
            return Collections.emptyList();
        }

        return resources.stream()
                .filter(Objects::nonNull)
                .map(this::toResourceEntity)
                .sorted(Comparator.comparingInt(ExternalResourceEntity::getOrder))
                .toList();
    }

    private ExternalResourceEntity toResourceEntity(ExternalResource dto) {
        ExternalResourceEntity entity = new ExternalResourceEntity();

        entity.setType(dto.getType().trim().toUpperCase());
        entity.setTitle(dto.getTitle().trim());
        entity.setUrl(dto.getUrl().trim());
        entity.setSource(dto.getSource().trim());
        entity.setOrder(dto.getOrder());

        return entity;
    }

}

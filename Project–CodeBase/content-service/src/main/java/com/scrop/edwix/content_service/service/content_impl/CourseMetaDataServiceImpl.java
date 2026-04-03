package com.scrop.edwix.content_service.service.content_impl;

import com.scrop.edwix.content_service.converter.CourseConverter;
import com.scrop.edwix.content_service.converter.CourseRecommendationConverter;
import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.entity.content.ModuleEntity;
import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.enums.CourseStatus;
import com.scrop.edwix.content_service.exceptions.ResourceNotFoundException;
import com.scrop.edwix.content_service.exceptions.UnauthorizedActionException;
import com.scrop.edwix.content_service.model.CourseStructureDto;
import com.scrop.edwix.content_service.model.ModuleOrderDto;
import com.scrop.edwix.content_service.model.course.*;
import com.scrop.edwix.content_service.model.patch.course_patch.CoursePatchDto;
import com.scrop.edwix.content_service.model.patch.course_patch.ModuleDeletionDto;
import com.scrop.edwix.content_service.model.patch.order_patch.ModuleOrderPatchDto;
import com.scrop.edwix.content_service.model.patch.course_patch.ModulePatchDto;
import com.scrop.edwix.content_service.model.response.CourseDtoResponse;
import com.scrop.edwix.content_service.model.response.CourseRecommendationDTO;
import com.scrop.edwix.content_service.repository.CourseRepository;
import com.scrop.edwix.content_service.repository.ModuleRepository;
import com.scrop.edwix.content_service.service.CourseMetaDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CourseMetaDataServiceImpl implements CourseMetaDataService {

    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private CourseConverter courseConverter;
    @Autowired
    private ModuleRepository moduleRepository;
    @Autowired
    private CourseRecommendationConverter recommendationConverter;

    @Override
    public CourseDtoResponse createCourse(CourseDto dto) {
        CourseEntity entity = courseConverter.toEntity(dto);
        List<ModuleEntity> modules = new ArrayList<>();
        int order = 1;
        for (ModuleDto mDto : dto.getModules()) {
            ModuleEntity module = courseConverter.toModuleEntity(mDto);
            module.setOrder(order++);
            modules.add(module);
        }
        entity.setModules(modules);
        CourseEntity saved = courseRepository.save(entity);
        return courseConverter.toDto(saved);
    }

    public void updateCourse(String courseId, CoursePatchDto dto, String tutorId) {

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }

       // if (course.getStatus() == CourseStatus.PUBLISHED) {
         //   validateEditAllowed(course); // explained in Part 2
       // }

        if (dto.getTitle() != null)
            course.setTitle(dto.getTitle().trim());

        if (dto.getDescription() != null)
            course.setDescription(dto.getDescription().trim());

        if (dto.getTags() != null) {
            Set<String> tags = course.getTags() != null
                    ? new HashSet<>(course.getTags())
                    : new HashSet<>();

            if (dto.getTags().getAdd() != null) {
                tags.addAll(normalizeTags(dto.getTags().getAdd()));
            }

            if (dto.getTags().getRemove() != null) {
                tags.removeAll(normalizeTags(dto.getTags().getRemove()));
            }

            course.setTags(tags);
        }

        if (dto.getModules() != null) {
            patchModules(course, dto.getModules());
        }

        course.setUpdatedAt(Instant.now());
        courseRepository.save(course);
    }
    @Transactional
    @Override
    public void reorderModules(String courseId, ModuleOrderPatchDto dto, String tutorId) {

        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getTutorId().equals(tutorId)) {
            throw new UnauthorizedActionException("Not your course");
        }

        List<ModuleEntity> modules = course.getModules();
        if (modules == null || modules.isEmpty()) {
            return;
        }

        Map<String, ModuleEntity> moduleMap = modules.stream()
                .collect(Collectors.toMap(ModuleEntity::getModuleId, m -> m));

        // Validate size
        if (dto.getModuleIds().size() != modules.size()) {
            throw new IllegalArgumentException("Module count mismatch");
        }

        List<ModuleEntity> reordered = new ArrayList<>();

        for (int i = 0; i < dto.getModuleIds().size(); i++) {
            String id = dto.getModuleIds().get(i);

            ModuleEntity module = moduleMap.get(id);
            if (module == null) {
                throw new ResourceNotFoundException("Module not found: " + id);
            }

            module.setOrder(i + 1);
            reordered.add(module);
        }

        course.setModules(reordered);
        courseRepository.save(course);
    }
    @Transactional
    @Override
    public void removeModule(ModuleDeletionDto dto) {

        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        if (!course.getTutorId().equals(dto.getTutorId())) {
            throw new UnauthorizedActionException("Not your course");
        }

        List<ModuleEntity> modules = course.getModules();
        if (modules == null || modules.isEmpty()) {
            throw new ResourceNotFoundException("No modules in course");
        }

        // Find module index
        int index = -1;
        for (int i = 0; i < modules.size(); i++) {
            if (modules.get(i).getModuleId().equals(dto.getModuleId())) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new ResourceNotFoundException("Module not found");
        }
        modules.remove(index);
        normalizeOrder(modules);
        courseRepository.save(course);

    }

    @Override
    public CourseStructureDto getOrder(String courseId) {
        CourseEntity course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        CourseStructureDto response = new CourseStructureDto();
        response.setCourseId(course.getCourseId());
        List<ModuleOrderDto> moduleDtos = course.getModules()
                .stream()
                .sorted(Comparator.comparing(ModuleEntity::getOrder))
                .map(module -> {
                    ModuleOrderDto dto = new ModuleOrderDto();
                    dto.setModuleId(module.getModuleId());
                    dto.setSequenceOrder(module.getOrder());
                    return dto;
                })
                .toList();

        response.setModules(moduleDtos);

        return response;
    }

    @Override
    public List<CourseRecommendationDTO> getTopCoursesByLevel(CourseLevel level) {
        return courseRepository
                .findTop3ByStatusAndLevelOrderByRankingFinalRankDesc(
                        CourseStatus.PUBLISHED,
                        level
                )
                .stream()
                .map(recommendationConverter::toDTO)
                .toList();
    }

    @Override
    public CourseEntity getCourse(String courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }


    private void normalizeOrder(List<ModuleEntity> modules) {
        for (int i = 0; i < modules.size(); i++) {
            modules.get(i).setOrder(i + 1);
        }
    }
    private void patchModules(CourseEntity course, List<ModulePatchDto> patches) {

        if (course.getModules() == null) {
            course.setModules(new ArrayList<>());
        }

        Map<String, ModuleEntity> moduleMap = course.getModules().stream()
                .collect(Collectors.toMap(ModuleEntity::getModuleId, m -> m));

        for (ModulePatchDto patch : patches) {

            switch (patch.getAction()) {

                case ADD -> {
                    ModuleEntity module = courseConverter.toNewModuleEntity(patch);
                    module.setOrder(course.getModules().size() + 1);
                    course.getModules().add(module);
                }

                case UPDATE -> {
                    ModuleEntity module = moduleMap.get(patch.getModuleId());
                    if (module == null) {
                        throw new ResourceNotFoundException("Module not found");
                    }
                    applyModulePatch(module, patch);
                }
            }
        }

        // CRITICAL
        normalizeModuleOrder(course.getModules());
    }
    private void normalizeModuleOrder(List<ModuleEntity> modules) {
        modules.sort(Comparator.comparingInt(ModuleEntity::getOrder));

        for (int i = 0; i < modules.size(); i++) {
            modules.get(i).setOrder(i + 1);
        }
    }


    private void applyModulePatch(ModuleEntity module, ModulePatchDto patch) {

        if (patch.getTitle() != null) {
            module.setTitle(patch.getTitle().trim());
        }

        if (patch.getDescription() != null) {
            module.setDescription(patch.getDescription().trim());
        }


        if (patch.getLessonIds() != null) {
            module.setLessonIds(normalizeIds(patch.getLessonIds()));
        }

        if (patch.getQuizIds() != null) {
            module.setQuizIds(normalizeIds(patch.getQuizIds()));
        }

        if (patch.getAssignmentIds() != null) {
            module.setAssignmentIds(normalizeIds(patch.getAssignmentIds()));
        }
    }
    private Set<String> normalizeTags(Set<String> tags) {
        if (tags == null || tags.isEmpty()) return Set.of();

        return tags.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
    }

    private List<String> normalizeIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        return ids.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()        // prevent duplicates
                .toList();         // preserves order
    }



}

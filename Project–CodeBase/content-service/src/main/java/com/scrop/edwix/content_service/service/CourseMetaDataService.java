package com.scrop.edwix.content_service.service;

import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.model.CourseStructureDto;
import com.scrop.edwix.content_service.model.course.*;
import com.scrop.edwix.content_service.model.patch.course_patch.CoursePatchDto;
import com.scrop.edwix.content_service.model.patch.course_patch.ModuleDeletionDto;
import com.scrop.edwix.content_service.model.patch.order_patch.ModuleOrderPatchDto;
import com.scrop.edwix.content_service.model.response.CourseDtoResponse;
import com.scrop.edwix.content_service.model.response.CourseRecommendationDTO;

import java.util.List;


public interface CourseMetaDataService {

    // Course lifecycle
    CourseDtoResponse createCourse(CourseDto dto);
    void updateCourse(String courseId, CoursePatchDto dto, String tutorId);
    void reorderModules(String courseId, ModuleOrderPatchDto patches, String tutorId);
    void removeModule(ModuleDeletionDto dto);
    CourseStructureDto getOrder(String courseId);
    List<CourseRecommendationDTO> getTopCoursesByLevel(CourseLevel level);
    CourseEntity getCourse(String courseId);
}

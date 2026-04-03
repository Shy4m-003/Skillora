package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.entity.content.CourseEntity;
import com.scrop.edwix.content_service.enums.CourseLevel;
import com.scrop.edwix.content_service.model.CourseStructureDto;
import com.scrop.edwix.content_service.model.course.CourseDto;
import com.scrop.edwix.content_service.model.patch.course_patch.CoursePatchDto;
import com.scrop.edwix.content_service.model.patch.order_patch.ModuleOrderPatchDto;
import com.scrop.edwix.content_service.model.response.CourseDtoResponse;
import com.scrop.edwix.content_service.model.response.CourseRecommendationDTO;
import com.scrop.edwix.content_service.service.content_impl.CourseMetaDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/courses")
@CrossOrigin(origins = "http://localhost:4200")
public class CourseController {

    @Autowired
    private CourseMetaDataServiceImpl courseMetaDataService;

    @PostMapping("/post")
    public ResponseEntity<CourseDtoResponse> createCourse(@RequestBody CourseDto dto) {
        CourseDtoResponse courseDtoResponse;
        courseDtoResponse = courseMetaDataService.createCourse(dto);
        return new ResponseEntity<>(courseDtoResponse, HttpStatus.OK);
    }
    @GetMapping("/{courseId}")
    public ResponseEntity<CourseEntity> getCourse(@PathVariable String courseId){
        CourseEntity entity;
        entity = courseMetaDataService.getCourse(courseId);
        return new ResponseEntity<>(entity, HttpStatus.OK);
    }

    @PatchMapping("/patch/{courseId}/{tutorId}")
    public ResponseEntity<Void> updateCourse(
            @PathVariable String courseId,
            @PathVariable String tutorId,
            @RequestBody CoursePatchDto dto
    ) {
        courseMetaDataService.updateCourse(courseId, dto, tutorId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PutMapping("/{courseId}/modules/order/{tutorId}")
    public void reorderModules(
            @PathVariable String courseId,
            @RequestBody ModuleOrderPatchDto patches,
            @PathVariable String tutorId
    ) {
        courseMetaDataService.reorderModules(courseId, patches, tutorId);
    }
    @GetMapping("/recommendations")
    public ResponseEntity<List<CourseRecommendationDTO>> getTopCoursesByLevel(
            @RequestParam CourseLevel level
    ) {
        return ResponseEntity.ok(
                courseMetaDataService.getTopCoursesByLevel(level)
        );
    }
}


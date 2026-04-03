package com.scrop.edwix.content_service.controller;

import com.scrop.edwix.content_service.model.CourseStructureDto;
import com.scrop.edwix.content_service.service.content_impl.CourseMetaDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses/module-order")
public class OrderController {
    @Autowired
    private CourseMetaDataServiceImpl courseMetaDataService;
    @GetMapping("/{courseId}")
    public ResponseEntity<CourseStructureDto> getOrder(@PathVariable String courseId){
        return ResponseEntity.ok(courseMetaDataService.getOrder(courseId));
    }
}

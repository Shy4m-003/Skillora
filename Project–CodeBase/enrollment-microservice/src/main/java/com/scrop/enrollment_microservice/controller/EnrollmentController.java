package com.scrop.enrollment_microservice.controller;


import com.scrop.enrollment_microservice.model.EnrollmentDto;
import com.scrop.enrollment_microservice.model.EnrollmentResponseDto;

import com.scrop.enrollment_microservice.model.UnlockNextModuleRequest;
import com.scrop.enrollment_microservice.model.UnlockNextModuleResponse;
import com.scrop.enrollment_microservice.service.impl.EnrollmentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollment")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentServiceImpl enrollmentService;

    @PostMapping("/enroll-course")
    public ResponseEntity<EnrollmentResponseDto> enrollment(@RequestBody EnrollmentDto dto){
        EnrollmentResponseDto responseDto = new EnrollmentResponseDto();
        responseDto.setEnrollmentId(enrollmentService.enroll(dto.getStudentId(), dto.getCourseId()));
        return ResponseEntity.ok(responseDto);
    }
    @PostMapping("/unlock-next")
    public ResponseEntity<UnlockNextModuleResponse> unlockNextModule(
            @RequestBody UnlockNextModuleRequest request) {

        UnlockNextModuleResponse response =
                enrollmentService.unlockNextModule(request);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{userId}")
    public ResponseEntity<String> getCourseId(@PathVariable Long userId){
        return ResponseEntity.ok(enrollmentService.getCourseId(userId));
    }
}

package com.scrop.edwix.userprofile_service.controller;

import com.scrop.edwix.userprofile_service.model.learning_context.LearningContextDto;
import com.scrop.edwix.userprofile_service.service.user_learning_context_service_impl.LearningContextServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/LearningContext")
@CrossOrigin(origins = "http://localhost:4200")
public class LearningContextController {

    @Autowired
    private LearningContextServiceImpl learningContextService;

    @PostMapping("/post")
    public ResponseEntity<LearningContextDto> saveOrUpdate ( @RequestBody LearningContextDto dto){
        dto = learningContextService.saveOrUpdate(dto);
        return new ResponseEntity<>(dto, HttpStatus.OK);

    }

}

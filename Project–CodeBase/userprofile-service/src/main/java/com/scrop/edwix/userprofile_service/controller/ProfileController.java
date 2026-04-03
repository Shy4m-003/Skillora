package com.scrop.edwix.userprofile_service.controller;

import com.scrop.edwix.userprofile_service.model.Profile.UserProfileDto;
import com.scrop.edwix.userprofile_service.service.userprofile_service_impl.UserProfileServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("api/v1/user-profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    @Autowired
    private UserProfileServiceImpl userProfileService;



    @PostMapping("/post/{id}")
    public ResponseEntity<UserProfileDto> saveOrUpdate (@PathVariable Long id, @RequestBody UserProfileDto dto){
        dto = userProfileService.updateProfile(dto,id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
    @GetMapping("fetch-profile/{id}")
    public ResponseEntity<UserProfileDto> fetchUserProfile(@PathVariable Long id){
        UserProfileDto dto = userProfileService.fetchUserProfile(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
    @GetMapping("fetch-email/{id}")
    public String fetchEmail(@PathVariable Long id){
        return userProfileService.fetchEmail(id);
    }
}

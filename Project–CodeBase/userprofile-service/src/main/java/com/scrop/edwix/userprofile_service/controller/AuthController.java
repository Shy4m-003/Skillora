package com.scrop.edwix.userprofile_service.controller;

import com.scrop.edwix.userprofile_service.authentication_configuration.JwtService;
import com.scrop.edwix.userprofile_service.customizations.CustomUserDetailsImpl;
import com.scrop.edwix.userprofile_service.customizations.CustomUserDetailsServiceImpl;
import com.scrop.edwix.userprofile_service.model.request.*;
import com.scrop.edwix.userprofile_service.model.response.AuthResponseDto;
import com.scrop.edwix.userprofile_service.service.user_credentials_service_impl.UserCredentialsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private UserCredentialsServiceImpl userCredentialsService;
    @Autowired
    private CustomUserDetailsServiceImpl customUserDetailsService;
    @Autowired
    private JwtService jwtService;
    @PostMapping("/sign-up")
    public ResponseEntity<SignUpDto> signUp(@RequestBody SignUpDto dto){
        AuthResponseDto authResponseDto = userCredentialsService.signUp(dto);
        CustomUserDetailsImpl userDetailsService = (CustomUserDetailsImpl) customUserDetailsService
                .loadUserByUsername(dto.getEmailId());
        String token = this.jwtService.generateToken(userDetailsService);
        return new ResponseEntity(token, HttpStatus.OK);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginDto> login(@RequestBody LoginDto dto){
        AuthResponseDto authResponseDto = userCredentialsService.logIn(dto);
        CustomUserDetailsImpl userDetails = (CustomUserDetailsImpl) customUserDetailsService
                .loadUserByUsername(dto.getEmailId());
        String token = this.jwtService.generateToken(userDetails);
        return new ResponseEntity(token,HttpStatus.OK);
    }
    @PatchMapping("/change-password/{id}")
    public void changePassword(@RequestBody EditCredDto dto, @PathVariable Long id){
        userCredentialsService.changePassword(id,dto);
    }
    @PatchMapping("/change-emailId/{id}")
    public void changeEmailId(@RequestBody EditEmailDto dto, @PathVariable Long id){
        userCredentialsService.changeEmailId(id,dto);
    }
    @DeleteMapping("/delete-account/{id}")
    public ResponseEntity<?> deleteAccount(@RequestBody DeleteAccountDto dto, @PathVariable Long id){
        userCredentialsService.deleteAccount(id, dto);
        return  ResponseEntity.ok(HttpStatus.OK);
    }
}

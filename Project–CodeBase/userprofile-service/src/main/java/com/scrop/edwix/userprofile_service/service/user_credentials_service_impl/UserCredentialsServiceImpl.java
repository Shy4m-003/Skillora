package com.scrop.edwix.userprofile_service.service.user_credentials_service_impl;

import com.scrop.edwix.userprofile_service.converter.UserCredConverter;
import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.exceptions.InvalidOperationException;
import com.scrop.edwix.userprofile_service.exceptions.UnauthorizedActionException;
import com.scrop.edwix.userprofile_service.exceptions.UserNotFoundException;
import com.scrop.edwix.userprofile_service.model.request.*;
import com.scrop.edwix.userprofile_service.model.response.AuthResponseDto;
import com.scrop.edwix.userprofile_service.repository.jpa.UserCredentialsRepository;
import com.scrop.edwix.userprofile_service.service.UserCredentialsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserCredentialsServiceImpl implements UserCredentialsService {
    @Autowired
    private UserCredConverter userCredConverter;
    @Autowired
    private UserCredentialsRepository userCredentialsRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDto signUp(SignUpDto dto) {
        if (userCredentialsRepository.existsByEmailId(dto.getEmailId())) {
            throw new InvalidOperationException("User already exists");
        }
        UserCredentialsEntity entity = userCredConverter.dtoToEntity(dto);
        userCredentialsRepository.save(entity);
        return userCredConverter.entityToDto(entity);
    }

    @Override
    public AuthResponseDto logIn(LoginDto dto) {
        UserCredentialsEntity entity = userCredentialsRepository.findByEmailId(dto.getEmailId()).orElseThrow(() -> new UserNotFoundException("User not found! Creat account"));
        if(!passwordEncoder.matches(dto.getPassword(),entity.getPasswordHash())){
            throw new UnauthorizedActionException("Invalid Credentials");
        }
            return userCredConverter.entityToDto(entity);
    }

    @Override
    public void changePassword(Long id,EditCredDto dto) {
        UserCredentialsEntity entity = userCredentialsRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found!"));
        // Verify existing password
        if(!passwordEncoder.matches(dto.getExistingPassword(),entity.getPasswordHash())){
            throw new UnauthorizedActionException("Invalid Credentials");
        }
        // Prevent reusing same password
        else if(passwordEncoder.matches(dto.getNewPassword(), entity.getPasswordHash())){
            throw new InvalidOperationException("new password and old password should not be same");
        }else{
            entity.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
            userCredentialsRepository.save(entity);
        }
    }

    @Override
    public void changeEmailId(Long userId, EditEmailDto dto) {

        UserCredentialsEntity entity = userCredentialsRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        // Step 1: Re-authenticate
        if (!passwordEncoder.matches(dto.getPassword(), entity.getPasswordHash())) {
            throw new UnauthorizedActionException("Invalid credentials");
        }

        // Step 2: Same email check
        if (entity.getEmailId().equalsIgnoreCase(dto.getNewEmailId())) {
            throw new InvalidOperationException("New email must be different");
        }

        // Step 3: Uniqueness check
        if (userCredentialsRepository.existsByEmailId(dto.getNewEmailId())) {
            throw new InvalidOperationException("Email already in use");
        }

        // Step 4: Update
        entity.setEmailId(dto.getNewEmailId());
        userCredentialsRepository.save(entity);
    }

    @Override
    public void deleteAccount(Long id, DeleteAccountDto dto) {
        UserCredentialsEntity entity = userCredentialsRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), entity.getPasswordHash())) {
            throw new UnauthorizedActionException("Invalid credentials");
        }
        userCredentialsRepository.delete(entity);
    }


}

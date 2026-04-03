package com.scrop.edwix.userprofile_service.service.userprofile_service_impl;

import com.scrop.edwix.userprofile_service.converter.UserProfileConverter;
import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.entity.profile.UserProfileEntity;
import com.scrop.edwix.userprofile_service.exceptions.UserNotFoundException;
import com.scrop.edwix.userprofile_service.model.Profile.UserProfileDto;
import com.scrop.edwix.userprofile_service.repository.jpa.UserCredentialsRepository;
import com.scrop.edwix.userprofile_service.repository.jpa.UserProfileRepository;
import com.scrop.edwix.userprofile_service.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Autowired
    private UserCredentialsRepository userCredentialsRepository;
    @Autowired
    private UserProfileRepository userProfileRepository;
    @Autowired
    private UserProfileConverter userProfileConverter;


    @Override
    public UserProfileDto updateProfile(UserProfileDto dto,Long id) {
        UserCredentialsEntity entity = userCredentialsRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        Optional<UserProfileEntity> existingDetailsOpt = userProfileRepository.findByUserCredentials_Id(id);
        UserProfileEntity savedEntity;
        if(existingDetailsOpt.isPresent()){
            UserProfileEntity existingDetails = existingDetailsOpt.get();
            existingDetails.setFullName(dto.getFullName());
            existingDetails.setInstitution(dto.getInstitution());
            existingDetails.setProfileImageUrl(dto.getInstitution());
            savedEntity = userProfileRepository.save(existingDetails);
        }else{
            UserProfileEntity newDetails = userProfileConverter.dtoToEntity(dto);
            newDetails.setUserCredentials(entity);
            savedEntity = userProfileRepository.save(newDetails);
        }
        return userProfileConverter.entityToDto(savedEntity);
    }

    @Override
    public UserProfileDto fetchUserProfile(Long id) {
        UserProfileEntity existingDetails = userProfileRepository
                .findByUserCredentials_Id(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return userProfileConverter.entityToDto(existingDetails);
    }
    public String fetchEmail(Long id){
        UserCredentialsEntity entity = userCredentialsRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        return entity.getEmailId();
    }
}

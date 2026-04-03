package com.scrop.edwix.userprofile_service.service;

import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.model.Profile.UserProfileDto;

public interface UserProfileService {
    UserProfileDto updateProfile(UserProfileDto dto,Long id);
    UserProfileDto fetchUserProfile(Long id);
}

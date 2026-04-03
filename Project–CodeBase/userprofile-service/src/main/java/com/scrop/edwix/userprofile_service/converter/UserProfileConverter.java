package com.scrop.edwix.userprofile_service.converter;

import com.scrop.edwix.userprofile_service.entity.profile.UserProfileEntity;
import com.scrop.edwix.userprofile_service.model.Profile.UserProfileDto;
import org.springframework.stereotype.Component;

@Component
public class UserProfileConverter {

    public UserProfileEntity dtoToEntity(UserProfileDto dto){
        UserProfileEntity entity = new UserProfileEntity();
        entity.setFullName(dto.getFullName());
        entity.setInstitution(dto.getInstitution());
        entity.setProfileImageUrl(dto.getProfileImageUrl());

        return entity;
    }

    public UserProfileDto entityToDto(UserProfileEntity entity){

        UserProfileDto dto = new UserProfileDto();
        dto.setFullName(entity.getFullName());
        dto.setInstitution(entity.getInstitution());
        dto.setProfileImageUrl(entity.getProfileImageUrl());

        return dto;
    }
}

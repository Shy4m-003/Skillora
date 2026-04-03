package com.scrop.edwix.userprofile_service.converter;


import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.model.request.SignUpDto;
import com.scrop.edwix.userprofile_service.model.response.AuthResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserCredConverter {

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserCredentialsEntity dtoToEntity(SignUpDto dto){
        UserCredentialsEntity credentials = new UserCredentialsEntity();
        credentials.setEmailId(dto.getEmailId());
        credentials.setPasswordHash(this.passwordEncoder.encode(dto.getPassword()));

        return credentials;
    }
    public AuthResponseDto entityToDto(UserCredentialsEntity userCredentials){
        AuthResponseDto dto = new AuthResponseDto();
        dto.setId(userCredentials.getId());
        return dto;
    }

}

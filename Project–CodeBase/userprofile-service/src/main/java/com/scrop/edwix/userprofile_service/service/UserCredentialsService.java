package com.scrop.edwix.userprofile_service.service;

import com.scrop.edwix.userprofile_service.model.request.*;
import com.scrop.edwix.userprofile_service.model.response.AuthResponseDto;

public interface UserCredentialsService {
    AuthResponseDto signUp(SignUpDto dto);
    AuthResponseDto logIn(LoginDto dto);
    void changePassword(Long id,EditCredDto dto);
    void changeEmailId(Long id, EditEmailDto dto);
    void deleteAccount(Long id, DeleteAccountDto dto);
}

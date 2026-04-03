package com.scrop.edwix.userprofile_service.repository.jpa;

import com.scrop.edwix.userprofile_service.entity.profile.UserProfileEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserProfileRepository extends CrudRepository<UserProfileEntity, Long> {
    Optional<UserProfileEntity> findByUserCredentials_Id(Long userCredentialsId);
}

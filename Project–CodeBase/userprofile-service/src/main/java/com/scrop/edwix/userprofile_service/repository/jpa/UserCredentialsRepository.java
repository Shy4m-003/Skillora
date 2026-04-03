package com.scrop.edwix.userprofile_service.repository.jpa;

import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserCredentialsRepository extends CrudRepository<UserCredentialsEntity, Long> {
    boolean existsByEmailId(String emailId);
    Optional<UserCredentialsEntity> findByEmailId(String emailId);
}

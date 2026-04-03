package com.scrop.edwix.userprofile_service.customizations;

import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import com.scrop.edwix.userprofile_service.repository.jpa.UserCredentialsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Primary
public class CustomUserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserCredentialsRepository userRepository;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserCredentialsEntity user = (UserCredentialsEntity)this.userRepository.findByEmailId(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new CustomUserDetailsImpl(user);
    }
}
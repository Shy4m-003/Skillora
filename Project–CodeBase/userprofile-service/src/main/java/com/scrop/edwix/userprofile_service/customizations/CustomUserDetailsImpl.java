package com.scrop.edwix.userprofile_service.customizations;


import com.scrop.edwix.userprofile_service.entity.auth.UserCredentialsEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetailsImpl implements UserDetails {
    private final UserCredentialsEntity user;

    public CustomUserDetailsImpl(UserCredentialsEntity user) {
        this.user = user;
    }

    public Long getId() {
        return this.user.getId();
    }

    public String getUsername() {
        return this.user.getEmailId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    public String getPassword() {
        return this.user.getPasswordHash();
    }


    public boolean isAccountNonExpired() {
        return true;
    }

    public boolean isAccountNonLocked() {
        return true;
    }

    public boolean isCredentialsNonExpired() {
        return true;
    }

    public boolean isEnabled() {
        return true;
    }
}

package com.vladaviekin.finport.test.auth.svc.dto.user;


import org.springframework.security.core.GrantedAuthority;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

public enum UserRole implements GrantedAuthority {

    USER, ADMIN;

    @Override
    public String getAuthority() {
        return name();
    }
}

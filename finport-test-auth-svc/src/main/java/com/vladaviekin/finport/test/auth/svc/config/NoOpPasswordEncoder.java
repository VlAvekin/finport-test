package com.vladaviekin.finport.test.auth.svc.config;


import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

public class NoOpPasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return rawPassword.toString().equals(encodedPassword);
    }
}

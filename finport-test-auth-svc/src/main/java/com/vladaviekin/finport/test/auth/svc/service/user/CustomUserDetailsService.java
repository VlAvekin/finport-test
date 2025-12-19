package com.vladaviekin.finport.test.auth.svc.service.user;

import com.vladaviekin.finport.test.auth.svc.dto.user.CustomUserDetails;
import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

/**
 * @author Vlad Aviekin
 * @date 29.01.2024
 */

@Primary
@Component
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        final UserEntity userEntity = userService.get(username);
        return new CustomUserDetails(userEntity);
    }
}

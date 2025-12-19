package com.vladaviekin.finport.test.auth.svc.service.user;


import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import com.vladaviekin.finport.test.auth.svc.repo.UserRepo;
import com.vladaviekin.finport.test.auth.svc.service.local.MessageLocaleLanguage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final MessageLocaleLanguage messageLocaleLanguage;
    private final UserRepo userRepo;

    public UserEntity get(String username) throws UsernameNotFoundException {
        return userRepo.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(messageLocaleLanguage
                                .massage("error.user.username.not.found"))
                );
    }

}

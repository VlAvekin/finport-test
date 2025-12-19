package com.vladaviekin.finport.test.auth.svc.service.auth;


import com.vladaviekin.finport.test.auth.svc.dto.token.ResponseToken;
import com.vladaviekin.finport.test.auth.svc.dto.user.RequestUserLogin;
import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import com.vladaviekin.finport.test.auth.svc.service.local.MessageLocaleLanguage;
import com.vladaviekin.finport.test.auth.svc.service.session.SessionService;
import com.vladaviekin.finport.test.auth.svc.service.user.UserService;
import com.vladaviekin.finport.test.auth.svc.service.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final MessageLocaleLanguage messageLocaleLanguage;
    private final JwtUtil jwtUtil;
    private final SessionService sessionService;
    private final UserService userService;

    public ResponseToken login(RequestUserLogin requestUserLogin) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            requestUserLogin.getUsername(),
                            requestUserLogin.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException(messageLocaleLanguage
                    .massage("error.token.incorrect.login.password"));
        }

        final UserEntity user = userService.get(requestUserLogin.getUsername());

        final UUID session = sessionService.createSession(user);

        final String access = jwtUtil.generateAccessToken(user, session);
        final String refresh = jwtUtil.generateRefreshToken(user, session);

        return ResponseToken.builder()
                .access(access)
                .refresh(refresh)
                .build();
    }
}

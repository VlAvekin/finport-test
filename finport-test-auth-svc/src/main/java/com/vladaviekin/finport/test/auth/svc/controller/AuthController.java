package com.vladaviekin.finport.test.auth.svc.controller;


import com.vladaviekin.finport.test.auth.svc.dto.token.ResponseToken;
import com.vladaviekin.finport.test.auth.svc.dto.user.RequestUserLogin;
import com.vladaviekin.finport.test.auth.svc.service.auth.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */


@RestController
@RequestMapping("${api.prefix}/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ResponseToken> login(@Valid @RequestBody RequestUserLogin requestUserLogin) {
        final ResponseToken token = authService.login(requestUserLogin);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

}

package com.vladaviekin.finport.test.auth.svc.controller;


import com.vladaviekin.finport.test.auth.svc.service.session.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@RestController
@RequestMapping("${api.prefix}/users")
@RequiredArgsConstructor
public class UsersController {

    private final SessionService sessionService;

    @GetMapping
    public ResponseEntity<Set<String>> getSessions() {
        final Set<String> usersSession = sessionService.getUsersSession();
        return new ResponseEntity<>(usersSession, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        sessionService.deleteSession(id);
        return ResponseEntity.ok().build();
    }
}

package com.vladaviekin.finport.test.auth.svc.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Duration;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Getter
@AllArgsConstructor
public class JwtModel {

    private String secret;

    private Duration access;

    private Duration refresh;
}

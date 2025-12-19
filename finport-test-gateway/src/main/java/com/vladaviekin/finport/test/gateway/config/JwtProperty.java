package com.vladaviekin.finport.test.gateway.config;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Getter
@AllArgsConstructor
@ConfigurationProperties("api.jwt")
public class JwtProperty {

    private String secret;

    private Duration access;

    private Duration refresh;
}

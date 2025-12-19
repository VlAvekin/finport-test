package com.vladaviekin.finport.test.gateway.config;


import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@Configuration
@EnableConfigurationProperties({JwtProperty.class})
public class AppConfig {
}

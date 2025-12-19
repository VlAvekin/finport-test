package com.vladaviekin.finport.test.auth.svc.config;


import com.vladaviekin.finport.test.auth.svc.config.property.ApiProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Configuration
@EnableConfigurationProperties({ApiProperty.class})
public class AppConfig {
}

package com.vladaviekin.finport.test.auth.svc.config.property;

import com.vladaviekin.finport.test.auth.svc.dto.JwtModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Getter
@AllArgsConstructor
@ConfigurationProperties("api")
public class ApiProperty {

    /**
     * prefix: api prefix /api
     */
    private String prefix = "/api";

    /**
     * language: Locale language
     */
    private Locale language;

    /**
     * jwt: app jwt token
     */
    private JwtModel jwt;

}

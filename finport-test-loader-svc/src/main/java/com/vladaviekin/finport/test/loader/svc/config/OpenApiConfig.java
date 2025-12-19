package com.vladaviekin.finport.test.loader.svc.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */


@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookingApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Finport Auth System API")
                        .version("1.0.0")
                        .description("API documentation for booking system"));
    }

}

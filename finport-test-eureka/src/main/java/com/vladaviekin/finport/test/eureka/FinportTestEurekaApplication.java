package com.vladaviekin.finport.test.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class FinportTestEurekaApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinportTestEurekaApplication.class, args);
    }

}

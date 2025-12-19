package com.vladaviekin.finport.test.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FinportTestGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinportTestGatewayApplication.class, args);
    }

}

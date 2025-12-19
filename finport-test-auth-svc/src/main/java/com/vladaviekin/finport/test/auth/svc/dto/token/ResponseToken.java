package com.vladaviekin.finport.test.auth.svc.dto.token;


import lombok.Builder;
import lombok.Data;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@Builder
public class ResponseToken {

    private String access;

    private String refresh;
}

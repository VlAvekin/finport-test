package com.vladaviekin.finport.test.gateway.service.util;


/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

public class Util {

    public static String tokenRemoveBearer(String token) {
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        return token;
    }

}

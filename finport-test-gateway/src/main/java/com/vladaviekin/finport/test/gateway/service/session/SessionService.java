package com.vladaviekin.finport.test.gateway.service.session;


import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@Service
@RequiredArgsConstructor
public class SessionService {

    private final static String SESSION = "session:";

    private final StringRedisTemplate redis;

    public boolean isSessionActive(String sessionId) {
        final String key = SESSION + sessionId;

        return Boolean.TRUE.equals(
                redis.hasKey(key)
        );
    }


}

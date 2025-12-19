package com.vladaviekin.finport.test.auth.svc.service.session;


import com.vladaviekin.finport.test.auth.svc.config.property.ApiProperty;
import com.vladaviekin.finport.test.auth.svc.dto.JwtModel;
import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Service
@RequiredArgsConstructor
public class SessionService {

    private final static String USER_SESSION = "user_session:";
    private final static String SESSION = "session:";

    private final ApiProperty apiProperty;

    private final StringRedisTemplate redis;

    public UUID createSession(UserEntity user) {
        final JwtModel jwt = apiProperty.getJwt();
        if (jwt == null)
            throw new RuntimeException("JwtModel is null");

        final UUID sessionId = UUID.randomUUID();

        final String userKey = USER_SESSION + user.getId();
        final String oldSession = redis.opsForValue().get(userKey);

        if (oldSession != null) {
            redis.delete(SESSION + oldSession);
        }

        redis.opsForValue().set(
                SESSION + sessionId,
                user.getUsername(),
                jwt.getAccess()
        );

        redis.opsForValue().set(userKey, sessionId.toString());

        return sessionId;
    }

    public Set<String> getUsersSession() {
        return redis.keys(SESSION + "*");
    }

    public boolean isSessionActive(String sessionId) {
        final String key = SESSION + sessionId;

        return Boolean.TRUE.equals(
                redis.hasKey(key)
        );
    }

    public void deleteSession(Long userId) {
        final String userKey = USER_SESSION + userId;
        final String oldSession = redis.opsForValue().get(userKey);

        if (oldSession != null) {
            redis.delete(SESSION + oldSession);
        }
    }

}

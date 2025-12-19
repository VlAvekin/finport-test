package com.vladaviekin.finport.test.auth.svc.service.util;


import com.vladaviekin.finport.test.auth.svc.config.property.ApiProperty;
import com.vladaviekin.finport.test.auth.svc.dto.JwtModel;
import com.vladaviekin.finport.test.auth.svc.dto.user.UserRole;
import com.vladaviekin.finport.test.auth.svc.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.*;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Component
@AllArgsConstructor
public class JwtUtil {

    private final ApiProperty apiProperty;

    public String extractUsername(String authToken) {
        return getClaimsFromToken(authToken)
                .getSubject();
    }

    public Claims getClaimsFromToken(String authToken) {
        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(authToken)
                .getPayload();
    }

    public boolean validateToken(String authToken) {
        try {
            return getClaimsFromToken(authToken)
                    .getExpiration()
                    .after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    public String generateAccessToken(UserEntity user, UUID sessionId) {
        final JwtModel jwt = getJwtModel();

        final List<String> roles = user.getRoles()
                .stream().map(UserRole::name).toList();

        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", roles);
        claims.put("sessionId", sessionId.toString());

        return generateToken(claims, user.getUsername(), jwt.getAccess());
    }

    public String generateRefreshToken(UserEntity user, UUID sessionId) {
        final JwtModel jwt = getJwtModel();

        Map<String, Object> claims = new HashMap<>();
        claims.put("sessionId", sessionId.toString());

        return generateToken(claims, user.getUsername(), jwt.getRefresh());
    }

    private String generateToken(Map<String, Object> claims, String username, Duration expirationTime) {
        getJwtModel();

        Date issuedAt = new Date(System.currentTimeMillis());
        Date expiration = new Date(System.currentTimeMillis() + expirationTime.toMillis());

        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(issuedAt)
                .expiration(expiration)
                .signWith(getSignInKey(), Jwts.SIG.HS256)
                .compact();
    }

    private SecretKey getSignInKey() {
        final JwtModel jwt = getJwtModel();

        final byte[] keyBytes = jwt.getSecret().getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private JwtModel getJwtModel() {
        final JwtModel jwt = apiProperty.getJwt();
        if (jwt == null)
            throw new RuntimeException("JwtModel is null");
        return jwt;
    }

}

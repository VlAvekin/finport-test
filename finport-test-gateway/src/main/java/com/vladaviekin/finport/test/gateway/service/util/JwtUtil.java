package com.vladaviekin.finport.test.gateway.service.util;

import com.vladaviekin.finport.test.gateway.config.JwtProperty;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Component
@AllArgsConstructor
public class JwtUtil {

    private final JwtProperty jwtProperty;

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


    private SecretKey getSignInKey() {

        final byte[] keyBytes = jwtProperty.getSecret().getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }


}

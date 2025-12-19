package com.vladaviekin.finport.test.gateway.filter;


import com.vladaviekin.finport.test.gateway.service.session.SessionService;
import com.vladaviekin.finport.test.gateway.service.util.JwtUtil;
import com.vladaviekin.finport.test.gateway.service.util.Util;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.security.SignatureException;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@Slf4j
@Component
@AllArgsConstructor
public class AuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final SessionService sessionService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");

        String username = null;
        String token = null;
        boolean validate = false;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = Util.tokenRemoveBearer(authHeader);
            try {
                validate = jwtUtil.validateToken(token);
                username = jwtUtil.extractUsername(token);

                final Claims claimsFromToken = jwtUtil.getClaimsFromToken(token);
                validate = validSession(claimsFromToken);

            } catch (ExpiredJwtException e) {
                log.debug(e.getMessage());
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean validSession(Claims claimsFromToken)  {
        final String session = claimsFromToken.get("sessionId", String.class);

        return sessionService.isSessionActive(session);
    }
}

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

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            final String token = Util.tokenRemoveBearer(authHeader);

            try {
                jwtUtil.validateToken(token);

                final Claims claims = jwtUtil.getClaimsFromToken(token);

                if (!validSession(claims)) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    return;
                }

                final String username = jwtUtil.extractUsername(token);

                final CustomHeaderRequestWrapper wrapped =
                        new CustomHeaderRequestWrapper(request);

                wrapped.addHeader("X-Username", username);

                filterChain.doFilter(wrapped, response);
                return;

            } catch (ExpiredJwtException e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean validSession(Claims claimsFromToken)  {
        final String session = claimsFromToken.get("sessionId", String.class);

        return sessionService.isSessionActive(session);
    }
}

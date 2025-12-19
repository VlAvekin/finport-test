package com.vladaviekin.finport.test.auth.svc.config;


import com.vladaviekin.finport.test.auth.svc.dto.user.UserRole;
import com.vladaviekin.finport.test.auth.svc.service.local.MessageLocaleLanguage;
import com.vladaviekin.finport.test.auth.svc.service.session.SessionService;
import com.vladaviekin.finport.test.auth.svc.service.util.JwtUtil;
import com.vladaviekin.finport.test.auth.svc.service.util.Util;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * @author Vlad Aviekin
 * date 19.12.2025
 */

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtRequestFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final MessageLocaleLanguage messageLocaleLanguage;
    private final SessionService sessionService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {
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
                log.debug(messageLocaleLanguage
                        .massage("error.token.lifetime.expired"));
            } catch (SignatureException e) {
                log.debug(messageLocaleLanguage
                        .massage("error.token.signature.incorrect"));
            }
        }


        if ( validate && username != null
                &&SecurityContextHolder.getContext().getAuthentication() == null){

            final Claims claimsFromToken = jwtUtil.getClaimsFromToken(token);

            final List<String> rolesFromToken = claimsFromToken.get("roles", List.class);

            final List<UserRole> authorities = rolesFromToken.stream()
                    .map(UserRole::valueOf)
                    .toList();

            final UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    authorities
            );
            final WebAuthenticationDetails details = new WebAuthenticationDetailsSource().buildDetails(request);
            authenticationToken.setDetails(details);
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        filterChain.doFilter(request, response);
    }

    private boolean validSession(Claims claimsFromToken) {
        final String session = claimsFromToken.get("sessionId", String.class);

        return sessionService.isSessionActive(session);
    }
}

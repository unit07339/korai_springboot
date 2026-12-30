package com.korai.study06.global.util.jwt;


import com.korai.study06.global.exception.ErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authorization.method.AuthorizationInterceptorsOrder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

//Authentication => 인증

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtProvider jwtProvider;
    private static final String PREFIX = "Bearer ";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
//        String authorization = request.getHeader("Authorization"); // 위랑 같은 코드
        if (authorization != null && authorization.startsWith(PREFIX)) {
            // Bearer 32w3ew4trkjerlk4k4jlkj23wwk4
            String accessToken = authorization.substring(PREFIX.length());
            try {
                Claims claims = jwtProvider.parse(accessToken, "access"); // bearer 떼고 토큰만 남기고 싶어서
                int userId = Integer.parseInt(claims.getSubject());
                List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(claims.get("role", String.class)));

                SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
                securityContext.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(userId, null, authorities));
                SecurityContextHolder.setContext(securityContext); // 고정 코드


            } catch (JwtException e) {
                request.setAttribute("jwtError", ErrorCode.JWT_ERROR);
            }
        } // 앞에 Bearer 가 붙으면 accessToken임
        filterChain.doFilter(request, response);
    } //Jwt 들어있을 때만 filter 검사
}

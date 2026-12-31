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
import org.springframework.security.core.Authentication;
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

                Authentication authentication = UsernamePasswordAuthenticationToken.authenticated(userId, null, authorities);
                SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
                securityContext.setAuthentication(authentication);
                SecurityContextHolder.setContext(securityContext); // 고정 코드


            } catch (JwtException e) {
                request.setAttribute("jwtError", ErrorCode.JWT_ERROR);
            }
        } // 앞에 Bearer 가 붙으면 accessToken임
        filterChain.doFilter(request, response);
    } //Jwt 들어있을 때만 filter 검사
}



//// 요청 한 번에 한 번만 실행되는 필터
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    // 토큰을 만들고 검사하는 도구
//    private final JwtProvider jwtProvider;
//
//    // 토큰 앞에 붙는 글자. 맨 뒤 공백도 포함!
//    private static final String PREFIX = "Bearer ";


//// 요청 헤더에서 Authorization 값을 꺼냄
//String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
//
//// 값이 있고, "Bearer "로 시작할 때만 검사
//if (authorization != null && authorization.startsWith(PREFIX)) {
//
//// 앞의 "Bearer " 7글자를 잘라 토큰만 남김
//String accessToken = authorization.substring(PREFIX.length());


//try {
//// 진짜인지, 만료됐는지, access용인지 검사하고 내용물을 꺼냄
//Claims claims = jwtProvider.parse(accessToken, "access");
//
//// 토큰 주인의 번호. 글자 "1"을 숫자 1로 바꿈
//int userId = Integer.parseInt(claims.getSubject());
//
//// 토큰 속 역할(role)을 시큐리티가 아는 권한 모양으로 바꿈
//List<SimpleGrantedAuthority> authorities =
//        List.of(new SimpleGrantedAuthority(claims.get("role", String.class)));


//// 빈 기록지를 만듦
//SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
//
//// "이 유저는 인증됨"이라고 적음 (누구, 비밀번호, 권한)
//    securityContext.setAuthentication(
//        UsernamePasswordAuthenticationToken.authenticated(userId, null, authorities));
//
//        // 시큐리티가 보는 곳에 기록지를 올려둠
//        SecurityContextHolder.setContext(securityContext);

//
//} catch (JwtException e) {
//        // 토큰이 잘못됐으면 요청에 "토큰 에러" 메모를 붙임
//        request.setAttribute("jwtError", ErrorCode.JWT_ERROR);
//}
//
//// 다음 단계로 넘김
//        filterChain.doFilter(request, response);

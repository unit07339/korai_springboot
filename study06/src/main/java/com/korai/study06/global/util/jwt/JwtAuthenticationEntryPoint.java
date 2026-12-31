package com.korai.study06.global.util.jwt;

import com.korai.study06.global.exception.ErrorCode;
import com.korai.study06.global.response.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RequiredArgsConstructor
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper;
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        System.out.println("시큐리티 예외 터지면 이쪽으로 옴.");
        System.out.println(request.getRequestURL());

        ErrorCode errorCode = ErrorCode.UNAUTHENTICATED; // 401
        if (request.getAttribute("jwtError") != null) {
            errorCode = (ErrorCode) request.getAttribute("jwtError");
        }

        response.setStatus(errorCode.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8);
        response.getWriter().println(objectMapper.writeValueAsString(ApiResponse.fail(errorCode)));
    }
}



//// 자바 객체를 JSON 글자로 바꾸는 도구
//private final ObjectMapper objectMapper;
//
//// 인증이 안 된 요청이 막히면 자동 실행됨
//public void commence(request, response, authException) {
//
//    // 기본 에러: 401 "잘못된 사용자 정보입니다."
//    ErrorCode errorCode = ErrorCode.UNAUTHENTICATED;
//
//    // Filter가 붙인 메모가 있으면 토큰 에러로 바꿈
//    if (request.getAttribute("jwtError") != null) {
//        errorCode = (ErrorCode) request.getAttribute("jwtError");
//    }
//
//    response.setStatus(errorCode.getStatus().value());          // 상태 번호
//    response.setContentType(MediaType.APPLICATION_JSON_VALUE);  // JSON이라고 알림
//    response.setCharacterEncoding(StandardCharsets.UTF_8);      // 한글 깨짐 방지
//    response.getWriter().println(                               // JSON으로 바꿔 전송
//            objectMapper.writeValueAsString(ApiResponse.fail(errorCode)));
//}
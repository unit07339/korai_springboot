//package com.korai.study07.global.util.jwt;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import lombok.Getter;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.sql.Date;
//import java.time.Duration;
//import java.time.Instant;
//import java.util.UUID;
//
//@Component
//public class JwtProvider {
//    private final SecretKey key;
//    @Getter
//    private final JwtProperties jwtProperties;
//
//    public JwtProvider(JwtProperties jwtProperties) {
//        this.jwtProperties = jwtProperties;
//        key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtProperties.getSecret()));
//    }
//
//    public String createAccessToken(int userId, String role) {
//        return createToken(userId, "access", role, jwtProperties.getAccessExpiration());
//    }
//
//    public String createRefreshToken(int userId) {
//        return createToken(userId, "refresh", null, jwtProperties.getRefreshExpiration());
//    }
//
//    public String createEmailVerifiedToken(int userId) {
//        return createToken(userId, "email_verified", null, jwtProperties.getEmailVerifiedExpiration());
//    }
//
//
//
//    public String createToken(int userId, String type, String role, Duration ttl) {
//        Instant now = Instant.now();
//        return Jwts.builder()
//                .id(UUID.randomUUID().toString()) // jti: 토큰마다 다른 값
//                .subject(String.valueOf(userId)) // sub: 토큰의 주인
//                .claim("type", type) // access / refresh 구분
//                .claim("role", role) // null이면 들어가지 않는다
//                .issuedAt(Date.from(now))
//                .expiration(Date.from(now.plus(ttl)))
//                .signWith(key)
//                .compact();
//    }
//
//    /** 서명, 만료 시간, 토큰 종류를 검증한다. 하나라도 틀리면 JwtException 발생 */
//    public Claims parse(String token, String expectedType) {
//        return Jwts.parser()
//                .verifyWith(key)
//                .require("type", expectedType)
//                .build() // 여기를 기점으로 다름
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//
//
//
//}

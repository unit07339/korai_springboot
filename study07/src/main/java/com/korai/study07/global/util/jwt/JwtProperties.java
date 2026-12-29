//package com.korai.study07.global.util.jwt;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//
//import java.time.Duration;
//
//@ConfigurationProperties(prefix = "jwt")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class JwtProperties {
//    private String secret;
//    private Duration accessExpiration; // "15m" → Duration 자동 변환
//    private Duration refreshExpiration;
//    private Duration emailVerifiedExpiration;
//    private boolean cookieSecure;
//}

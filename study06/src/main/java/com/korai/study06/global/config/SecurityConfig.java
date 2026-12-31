package com.korai.study06.global.config;

import com.korai.study06.global.util.jwt.JwtAuthenticationEntryPoint;
import com.korai.study06.global.util.jwt.JwtAuthenticationFilter;
import com.korai.study06.global.util.jwt.JwtProperties;
import com.korai.study06.global.util.jwt.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.time.Duration;
import java.util.List;

@Configuration
@EnableWebSecurity
@EnableConfigurationProperties(JwtProperties.class)
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtProvider jwtProvider;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;


    @Bean // 서버 실행하면 무조건 한 번은 호출됨
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                .cors(cors -> cors.configurationSource(null))
                .csrf(AbstractHttpConfigurer::disable) // 워터마크
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**", "/api/mails").permitAll()
                        .requestMatchers("/swagger-ui.html").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/v3/api-docs/**").permitAll()
                        .requestMatchers("/v3/api-docs.yaml").permitAll()
                        .requestMatchers("/.well-known/**").permitAll()
                        .requestMatchers("/error/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new JwtAuthenticationFilter(jwtProvider), UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthenticationEntryPoint));
        return http.build(); //RestAPI 로직
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new  CorsConfiguration();
        config.setAllowedOrigins(allowedOrigins);
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        config.setAllowCredentials(true);
        config.setMaxAge(Duration.ofHours(1));

        UrlBasedCorsConfigurationSource urlBasedCorsConfigurationSource = new UrlBasedCorsConfigurationSource();
        urlBasedCorsConfigurationSource.registerCorsConfiguration("/**", config);
        return urlBasedCorsConfigurationSource;
    }

    @Bean // mapper service 등등 처럼 어디서나 자동 객체 주입에 쓰일 수 있음
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

// bean은 IoC 컨테이너 안에서 생성된 객체 (인스턴스임, 인스턴스는 실존하는 것)
// IoC 제어의 역전, DI 의존성 주입(객체 간의 조립, @RequiredArgsconstructor 붙이고 private final PasswordEncoder~ 를 사용하는 것 = 의존성 주입)




//// 누구나 통과
//.requestMatchers("/.well-known/**").permitAll()
//.requestMatchers("/error/**").permitAll()
//.requestMatchers("/error").permitAll()
//
//// 나머지는 전부 인증 필요 (원래 있던 줄)
//.anyRequest().authenticated()


//// 내가 만든 필터를 시큐리티 기본 로그인 필터보다 앞에 세움
//.addFilterBefore(new JwtAuthenticationFilter(jwtProvider),
//UsernamePasswordAuthenticationFilter.class)
//
//// 인증이 안 된 요청은 이 담당자에게 보냄
//        .exceptionHandling(exception ->
//        exception.authenticationEntryPoint(jwtAuthenticationEntryPoint));


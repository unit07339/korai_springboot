package com.korai.study07.global.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        String jwtSchemeName = "bearerAuth";

        SecurityRequirement securityRequirement = new SecurityRequirement();
        securityRequirement.addList(jwtSchemeName);

        SecurityScheme securityScheme = new SecurityScheme();
        securityScheme
                .name(jwtSchemeName)
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        Components components = new Components();
        components.addSecuritySchemes(jwtSchemeName, securityScheme);

        Info info = new Info();
        info.title("API 명세서")
                .description("JWT 인증 적용된 API 문서")
                .version("v1.0.0");

        return new OpenAPI()
                .info(info)
                .addSecurityItem(securityRequirement)
                .components(components);
    }
}




//String jwtSchemeName = "bearerAuth";            // 인증 방식의 이름표
//
//securityRequirement.addList(jwtSchemeName);     // API들에 이 인증을 쓴다고 표시
//
//securityScheme.name(jwtSchemeName)
//    .type(SecurityScheme.Type.HTTP)             // HTTP 인증 방식
//    .scheme("bearer")                           // "Bearer "를 자동으로 붙여줌
//    .bearerFormat("JWT");                       // 토큰 종류는 JWT
//
//components.addSecuritySchemes(jwtSchemeName, securityScheme); // 이름표로 등록
//info.title(...).description(...).version(...);  // 문서 제목, 설명, 버전
//return new OpenAPI()...;                        // 전부 합쳐서 완성
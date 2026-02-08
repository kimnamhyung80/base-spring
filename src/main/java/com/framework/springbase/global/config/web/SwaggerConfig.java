package com.framework.springbase.global.config.web;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * ================================================================
 * Swagger/OpenAPI 설정
 * ================================================================
 * API 문서 자동 생성 설정
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Configuration
public class SwaggerConfig {

    @Value("${server.port:8080}")
    private String serverPort;

    @Bean
    public OpenAPI openAPI() {
        String securitySchemeName = "bearerAuth";
        
        return new OpenAPI()
                .info(apiInfo())
                .servers(List.of(
                        new Server()
                                .url("http://localhost:" + serverPort + "/api")
                                .description("Local Development Server")
                ))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT 토큰을 입력하세요 (Bearer 접두사 불필요)")
                        )
                );
    }

    private Info apiInfo() {
        return new Info()
                .title("Spring Base Framework API")
                .description("""
                        ## Spring Boot 기반 공통 프레임워크 API
                        
                        ### 인증 방식
                        - JWT Bearer Token 사용
                        - Access Token 유효기간: 1시간
                        - Refresh Token 유효기간: 7일
                        
                        ### 응답 형식
                        ```json
                        {
                          "success": true,
                          "message": "Success",
                          "data": { ... },
                          "timestamp": "2024-01-01T00:00:00"
                        }
                        ```
                        
                        ### 에러 응답 형식
                        ```json
                        {
                          "success": false,
                          "message": "Error",
                          "error": {
                            "code": "U001",
                            "message": "사용자를 찾을 수 없습니다"
                          },
                          "timestamp": "2024-01-01T00:00:00"
                        }
                        ```
                        """)
                .version("1.0.0")
                .contact(new Contact()
                        .name("Framework Team")
                        .email("framework@example.com"))
                .license(new License()
                        .name("MIT License")
                        .url("https://opensource.org/licenses/MIT"));
    }
}

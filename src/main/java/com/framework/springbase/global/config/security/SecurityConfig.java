package com.framework.springbase.global.config.security;

import com.framework.springbase.global.security.jwt.JwtAccessDeniedHandler;
import com.framework.springbase.global.security.jwt.JwtAuthenticationEntryPoint;
import com.framework.springbase.global.security.jwt.JwtAuthenticationFilter;
import com.framework.springbase.global.security.oauth2.CustomOAuth2UserService;
import com.framework.springbase.global.security.oauth2.HttpCookieOAuth2AuthorizationRequestRepository;
import com.framework.springbase.global.security.oauth2.OAuth2AuthenticationFailureHandler;
import com.framework.springbase.global.security.oauth2.OAuth2AuthenticationSuccessHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;
import org.springframework.security.web.header.writers.XXssProtectionHeaderWriter;
import org.springframework.web.cors.CorsConfigurationSource;

/**
 * ================================================================
 * Spring Security 설정 (JWT + OAuth2 조건부)
 * ================================================================
 * - JWT 기반 인증 (기본)
 * - OAuth2 소셜 로그인 (조건부 - oauth 프로필 활성화 시)
 * - CORS, CSRF, Session 설정
 * - 보안 헤더 설정
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
    private final CorsConfigurationSource corsConfigurationSource;
    
    // OAuth2 (조건부 주입 - oauth 프로필 활성화 시에만)
    @Autowired(required = false)
    private CustomOAuth2UserService customOAuth2UserService;
    
    @Autowired(required = false)
    private OAuth2AuthenticationSuccessHandler oAuth2AuthenticationSuccessHandler;
    
    @Autowired(required = false)
    private OAuth2AuthenticationFailureHandler oAuth2AuthenticationFailureHandler;
    
    @Autowired(required = false)
    private HttpCookieOAuth2AuthorizationRequestRepository httpCookieOAuth2AuthorizationRequestRepository;

    // 인증 예외 경로
    private static final String[] AUTH_WHITELIST = {
            // Auth endpoints
            "/api/v1/auth/**",
            // 중복 확인 (비로그인 상태에서도 가능)
            "/api/v1/users/check-email",
            "/api/v1/users/check-username",
            // OAuth2
            "/oauth2/**",
            "/login/oauth2/**",
            // Swagger
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/api-docs/**",
            // H2 Console
            "/h2-console/**",
            // Actuator Health
            "/actuator/health",
            "/actuator/info",
            // Static resources
            "/favicon.ico",
            "/error",
            // Public API
            "/api/v1/public/**",
            // CommonCode (공개 조회)
            "/api/v1/codes/**"
    };

    // 읽기 전용 공개 경로
    private static final String[] PUBLIC_GET_ENDPOINTS = {
            "/api/v1/sample/**"
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // CORS 설정
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                
                // CSRF 비활성화 (JWT 사용)
                .csrf(AbstractHttpConfigurer::disable)
                
                // Form Login 비활성화
                .formLogin(AbstractHttpConfigurer::disable)
                
                // HTTP Basic 비활성화
                .httpBasic(AbstractHttpConfigurer::disable)
                
                // 세션 사용 안함 (Stateless)
                .sessionManagement(session -> 
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                
                // 인증/인가 예외 처리
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler))
                
                // 요청별 인가 설정
                .authorizeHttpRequests(auth -> auth
                        // 인증 예외 경로
                        .requestMatchers(AUTH_WHITELIST).permitAll()
                        // GET 요청 공개 경로
                        .requestMatchers(HttpMethod.GET, PUBLIC_GET_ENDPOINTS).permitAll()
                        // OPTIONS 요청 허용 (CORS preflight)
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // Admin 전용 경로
                        .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
                        // 그 외 모든 요청은 인증 필요
                        .anyRequest().authenticated())
                
                // 보안 헤더 설정
                .headers(headers -> headers
                        // H2 Console을 위한 Frame 옵션 (같은 origin에서만 허용)
                        .frameOptions(frame -> frame.sameOrigin())
                        // XSS 보호 (브라우저 내장 XSS 필터 활성화)
                        .xssProtection(xss -> xss
                                .headerValue(XXssProtectionHeaderWriter.HeaderValue.ENABLED_MODE_BLOCK))
                        // Content-Type 스니핑 방지
                        .contentTypeOptions(contentType -> {})
                        // Referrer 정책 (외부 사이트로 정보 유출 방지)
                        .referrerPolicy(referrer -> referrer
                                .policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN))
                        // 권한 정책 (민감한 기능 제한)
                        .permissionsPolicy(permissions -> permissions
                                .policy("geolocation=(), microphone=(), camera=(), payment=()"))
                );
        
        // OAuth2 로그인 설정 (조건부 - oauth 프로필 활성화 시에만)
        if (isOAuth2Enabled()) {
            log.info("OAuth2 소셜 로그인이 활성화되었습니다.");
            http.oauth2Login(oauth2 -> oauth2
                    .authorizationEndpoint(authorization -> authorization
                            .baseUri("/oauth2/authorize")
                            .authorizationRequestRepository(httpCookieOAuth2AuthorizationRequestRepository))
                    .redirectionEndpoint(redirection -> redirection
                            .baseUri("/login/oauth2/code/*"))
                    .userInfoEndpoint(userInfo -> userInfo
                            .userService(customOAuth2UserService))
                    .successHandler(oAuth2AuthenticationSuccessHandler)
                    .failureHandler(oAuth2AuthenticationFailureHandler));
        } else {
            log.info("OAuth2 소셜 로그인이 비활성화되었습니다. (JWT 인증만 사용)");
        }
                
        // JWT 필터 추가
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
    
    /**
     * OAuth2가 활성화되었는지 확인
     * (OAuth2 관련 빈들이 모두 주입되었는지 확인)
     */
    private boolean isOAuth2Enabled() {
        return customOAuth2UserService != null 
            && oAuth2AuthenticationSuccessHandler != null
            && oAuth2AuthenticationFailureHandler != null
            && httpCookieOAuth2AuthorizationRequestRepository != null;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}

package com.framework.springbase.global.config.db;

import com.framework.springbase.global.security.oauth2.CustomUserPrincipal;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * ================================================================
 * JPA Auditing AuditorAware 설정
 * ================================================================
 * createdBy, updatedBy 필드 자동 입력을 위한 설정
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Configuration
public class AuditConfig {

    /**
     * 현재 인증된 사용자 정보를 반환하는 AuditorAware Bean
     * 
     * - createdBy: 엔티티 생성 시 자동으로 현재 사용자 ID 설정
     * - updatedBy: 엔티티 수정 시 자동으로 현재 사용자 ID 설정
     */
    @Bean
    public AuditorAware<String> auditorAware() {
        return () -> {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication == null || 
                !authentication.isAuthenticated() ||
                authentication.getPrincipal().equals("anonymousUser")) {
                return Optional.of("system");
            }

            // CustomUserPrincipal인 경우 사용자 ID 반환
            Object principal = authentication.getPrincipal();
            if (principal instanceof CustomUserPrincipal userPrincipal) {
                return Optional.of(String.valueOf(userPrincipal.getId()));
            }

            // 그 외의 경우 principal의 이름 반환
            return Optional.of(authentication.getName());
        };
    }
}

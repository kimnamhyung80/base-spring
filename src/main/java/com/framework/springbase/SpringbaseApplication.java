package com.framework.springbase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * ================================================================
 * Spring Base Framework Application
 * ================================================================
    김남형이 만든  REST API 프레임워크
 * 
 * - JWT + OAuth2 인증
 * - JPA + MyBatis 이중 지원
 * - Redis 캐싱
 * - PostgreSQL / Oracle / MySQL
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@SpringBootApplication
@EnableCaching      // 캐싱 활성화
@EnableAsync        // 비동기 처리 활성화
@EnableScheduling   // 스케줄링 활성화
public class SpringbaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbaseApplication.class, args);
    }
}

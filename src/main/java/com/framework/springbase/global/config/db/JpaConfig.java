package com.framework.springbase.global.config.db;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * ================================================================
 * JPA 설정
 * ================================================================
 * JPA Auditing, Repository 스캔 등 설정
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@EnableJpaRepositories(basePackages = "com.framework.springbase.domain")
@EnableTransactionManagement
public class JpaConfig {
}

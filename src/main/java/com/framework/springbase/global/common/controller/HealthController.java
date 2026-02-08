package com.framework.springbase.global.common.controller;

import com.framework.springbase.global.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ================================================================
 * Health Check Controller
 * ================================================================
 * 서버 상태 및 시스템 정보 확인 API
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Tag(name = "Health", description = "서버 상태 확인 API")
@RestController
@RequestMapping("/api/v1/public")
@RequiredArgsConstructor
public class HealthController {

    @Value("${spring.application.name:springbase}")
    private String applicationName;

    @Value("${spring.profiles.active:default}")
    private String activeProfile;

    /**
     * 서버 상태 확인
     */
    @Operation(summary = "서버 상태 확인", description = "서버가 정상 작동 중인지 확인합니다.")
    @GetMapping("/health")
    public ApiResponse<Map<String, Object>> health() {
        Map<String, Object> health = new LinkedHashMap<>();
        health.put("status", "UP");
        health.put("application", applicationName);
        health.put("profile", activeProfile);
        health.put("timestamp", LocalDateTime.now());
        return ApiResponse.success(health);
    }

    /**
     * 서버 정보 조회
     */
    @Operation(summary = "서버 정보", description = "서버의 기본 정보를 조회합니다.")
    @GetMapping("/info")
    public ApiResponse<Map<String, Object>> info() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("application", applicationName);
        info.put("version", "1.0.0");
        info.put("description", "Spring Base Framework - Enterprise Grade REST API");
        info.put("java.version", System.getProperty("java.version"));
        info.put("os.name", System.getProperty("os.name"));
        info.put("timezone", java.util.TimeZone.getDefault().getID());
        return ApiResponse.success(info);
    }

    /**
     * 서버 시간 조회
     */
    @Operation(summary = "서버 시간", description = "서버의 현재 시간을 조회합니다.")
    @GetMapping("/time")
    public ApiResponse<Map<String, Object>> time() {
        Map<String, Object> time = new LinkedHashMap<>();
        time.put("datetime", LocalDateTime.now());
        time.put("timestamp", System.currentTimeMillis());
        time.put("timezone", java.util.TimeZone.getDefault().getID());
        return ApiResponse.success(time);
    }
}

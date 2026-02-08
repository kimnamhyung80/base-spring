package com.framework.springbase.domain.code.controller;

import com.framework.springbase.domain.code.dto.CommonCodeResponse;
import com.framework.springbase.domain.code.service.CommonCodeService;
import com.framework.springbase.global.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ================================================================
 * 공통코드 Controller
 * ================================================================
 * 공통코드 조회 API
 * - 그룹별 코드 목록 조회
 * - 특정 코드 조회
 * - 하위 코드 조회 (계층형)
 * - 캐시 초기화 (관리자)
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Tag(name = "Common-Code", description = "공통코드 API")
@Slf4j
@RestController
@RequestMapping("/v1/codes")
@RequiredArgsConstructor
public class CommonCodeController {

    private final CommonCodeService commonCodeService;

    /**
     * 그룹별 코드 목록 조회
     */
    @Operation(summary = "그룹별 코드 목록 조회", description = "그룹 코드로 공통코드 목록을 조회합니다.")
    @GetMapping("/{groupCode}")
    public ResponseEntity<ApiResponse<List<CommonCodeResponse>>> getCodesByGroup(
            @Parameter(description = "그룹 코드", example = "USER_STATUS", required = true) 
            @PathVariable String groupCode,
            @Parameter(description = "간략 조회 여부 (셀렉트박스용)") 
            @RequestParam(defaultValue = "false") boolean simple) {
        
        log.debug("GET /v1/codes/{} - 코드 목록 조회, simple={}", groupCode, simple);
        
        List<CommonCodeResponse> response = simple 
                ? commonCodeService.getSimpleCodesByGroup(groupCode)
                : commonCodeService.getCodesByGroup(groupCode);
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * 특정 코드 조회
     */
    @Operation(summary = "특정 코드 조회", description = "그룹 코드와 코드로 공통코드를 조회합니다.")
    @GetMapping("/{groupCode}/{code}")
    public ResponseEntity<ApiResponse<CommonCodeResponse>> getCode(
            @Parameter(description = "그룹 코드", example = "USER_STATUS", required = true) 
            @PathVariable String groupCode,
            @Parameter(description = "코드", example = "ACTIVE", required = true) 
            @PathVariable String code) {
        
        log.debug("GET /v1/codes/{}/{} - 코드 조회", groupCode, code);
        
        return commonCodeService.getCode(groupCode, code)
                .map(response -> ResponseEntity.ok(ApiResponse.success(response)))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 하위 코드 목록 조회 (계층형 코드용)
     */
    @Operation(summary = "하위 코드 목록 조회", description = "상위 코드로 하위 코드 목록을 조회합니다.")
    @GetMapping("/{groupCode}/children/{parentCode}")
    public ResponseEntity<ApiResponse<List<CommonCodeResponse>>> getChildCodes(
            @Parameter(description = "그룹 코드", required = true) 
            @PathVariable String groupCode,
            @Parameter(description = "상위 코드", required = true) 
            @PathVariable String parentCode) {
        
        log.debug("GET /v1/codes/{}/children/{} - 하위 코드 조회", groupCode, parentCode);
        
        List<CommonCodeResponse> response = commonCodeService.getChildCodes(groupCode, parentCode);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    /**
     * 캐시 초기화 (관리자 전용)
     */
    @Operation(summary = "캐시 초기화", description = "공통코드 캐시를 초기화합니다. (관리자 전용)")
    @PostMapping("/cache/evict")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> evictCache(
            @Parameter(description = "그룹 코드 (없으면 전체 초기화)") 
            @RequestParam(required = false) String groupCode) {
        
        if (groupCode != null && !groupCode.isEmpty()) {
            log.info("POST /v1/codes/cache/evict - 캐시 초기화: {}", groupCode);
            commonCodeService.evictCache(groupCode);
        } else {
            log.info("POST /v1/codes/cache/evict - 전체 캐시 초기화");
            commonCodeService.evictAllCache();
        }
        
        return ResponseEntity.ok(ApiResponse.success("캐시 초기화 완료"));
    }
}

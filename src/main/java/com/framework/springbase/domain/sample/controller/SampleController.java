package com.framework.springbase.domain.sample.controller;

import com.framework.springbase.domain.sample.dto.*;
import com.framework.springbase.domain.sample.service.SampleService;
import com.framework.springbase.global.common.dto.ApiResponse;
import com.framework.springbase.global.common.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * ================================================================
 * Sample Controller
 * ================================================================
 * REST API 예시 - JPA/MyBatis 혼용
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Tag(name = "Sample", description = "샘플 API (JPA + MyBatis)")
@Slf4j
@RestController
@RequestMapping("/api/v1/samples")
@RequiredArgsConstructor
public class SampleController {

    private final SampleService sampleService;

    // ========================================================================
    // JPA 기반 API
    // ========================================================================

    @Operation(summary = "목록 조회", description = "샘플 목록을 조회합니다 (JPA)")
    @GetMapping
    public ApiResponse<PageResponse<SampleResponseDto>> getList(
            @ModelAttribute SampleSearchDto search,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("[GET] /api/v1/samples - keyword: {}", search.getKeyword());
        return ApiResponse.success(sampleService.getList(search, pageable));
    }

    @Operation(summary = "상세 조회", description = "샘플 상세 정보를 조회합니다 (JPA)")
    @GetMapping("/{id}")
    public ApiResponse<SampleResponseDto> getById(
            @Parameter(description = "Sample ID") @PathVariable Long id) {
        log.info("[GET] /api/v1/samples/{}", id);
        return ApiResponse.success(sampleService.getById(id));
    }

    @Operation(summary = "생성", description = "새 샘플을 생성합니다 (JPA)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<SampleResponseDto> create(
            @Valid @RequestBody SampleCreateDto dto) {
        log.info("[POST] /api/v1/samples - title: {}", dto.getTitle());
        return ApiResponse.created(sampleService.create(dto));
    }

    @Operation(summary = "수정", description = "샘플을 수정합니다 (JPA)")
    @PatchMapping("/{id}")
    public ApiResponse<SampleResponseDto> update(
            @Parameter(description = "Sample ID") @PathVariable Long id,
            @Valid @RequestBody SampleUpdateDto dto) {
        log.info("[PATCH] /api/v1/samples/{}", id);
        return ApiResponse.success(sampleService.update(id, dto));
    }

    @Operation(summary = "삭제", description = "샘플을 삭제합니다 (Soft Delete)")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> delete(
            @Parameter(description = "Sample ID") @PathVariable Long id) {
        log.info("[DELETE] /api/v1/samples/{}", id);
        sampleService.delete(id);
        return ApiResponse.success();
    }

    // ========================================================================
    // MyBatis 기반 API
    // ========================================================================

    @Operation(summary = "목록 조회 (MyBatis)", description = "샘플 목록을 조회합니다 (MyBatis)")
    @GetMapping("/mybatis")
    public ApiResponse<PageResponse<SampleResponseDto>> getListByMybatis(
            @ModelAttribute SampleSearchDto search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("[GET] /api/v1/samples/mybatis - keyword: {}", search.getKeyword());
        return ApiResponse.success(sampleService.getListByMybatis(search, page, size));
    }

    @Operation(summary = "상세 조회 (MyBatis)", description = "샘플 상세 정보를 조회합니다 (MyBatis)")
    @GetMapping("/mybatis/{id}")
    public ApiResponse<SampleResponseDto> getByIdMybatis(
            @Parameter(description = "Sample ID") @PathVariable Long id) {
        log.info("[GET] /api/v1/samples/mybatis/{}", id);
        return ApiResponse.success(sampleService.getByIdMybatis(id));
    }

    @Operation(summary = "상태별 통계", description = "상태별 샘플 개수를 조회합니다 (MyBatis)")
    @GetMapping("/statistics/status")
    public ApiResponse<List<Map<String, Object>>> getStatusStatistics() {
        log.info("[GET] /api/v1/samples/statistics/status");
        return ApiResponse.success(sampleService.getStatusStatistics());
    }

    @Operation(summary = "조회수 TOP N", description = "조회수 상위 샘플을 조회합니다 (MyBatis)")
    @GetMapping("/top")
    public ApiResponse<List<SampleResponseDto>> getTopByViewCount(
            @Parameter(description = "조회 개수") @RequestParam(defaultValue = "10") int limit) {
        log.info("[GET] /api/v1/samples/top - limit: {}", limit);
        return ApiResponse.success(sampleService.getTopByViewCount(limit));
    }
}

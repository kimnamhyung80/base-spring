package com.framework.springbase.domain.user.controller;

import com.framework.springbase.domain.user.dto.request.ChangePasswordRequest;
import com.framework.springbase.domain.user.dto.request.UpdateProfileRequest;
import com.framework.springbase.domain.user.dto.response.UserResponse;
import com.framework.springbase.domain.user.entity.UserStatus;
import com.framework.springbase.domain.user.service.AuthService;
import com.framework.springbase.domain.user.service.UserService;
import com.framework.springbase.global.common.dto.ApiResponse;
import com.framework.springbase.global.common.dto.PageResponse;
import com.framework.springbase.global.security.oauth2.CustomUserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * ================================================================
 * 사용자 Controller
 * ================================================================
 * 사용자 정보 조회, 수정, 탈퇴 API
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Tag(name = "User", description = "사용자 관련 API")
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    /**
     * 내 정보 조회
     */
    @Operation(summary = "내 정보 조회", description = "현재 로그인한 사용자의 정보를 조회합니다.")
    @GetMapping("/me")
    public ApiResponse<UserResponse> getMyInfo(
            @AuthenticationPrincipal CustomUserPrincipal principal) {
        log.info("[GET] /api/v1/users/me - userId: {}", principal.getId());
        return ApiResponse.success(userService.getMyInfo(principal.getId()));
    }

    /**
     * 프로필 수정
     */
    @Operation(summary = "프로필 수정", description = "현재 로그인한 사용자의 프로필을 수정합니다.")
    @PatchMapping("/me")
    public ApiResponse<UserResponse> updateProfile(
            @AuthenticationPrincipal CustomUserPrincipal principal,
            @Valid @RequestBody UpdateProfileRequest request) {
        log.info("[PATCH] /api/v1/users/me - userId: {}", principal.getId());
        return ApiResponse.success(userService.updateProfile(principal.getId(), request));
    }

    /**
     * 비밀번호 변경
     */
    @Operation(summary = "비밀번호 변경", description = "현재 로그인한 사용자의 비밀번호를 변경합니다.")
    @PatchMapping("/me/password")
    public ApiResponse<Void> changePassword(
            @AuthenticationPrincipal CustomUserPrincipal principal,
            @Valid @RequestBody ChangePasswordRequest request) {
        log.info("[PATCH] /api/v1/users/me/password - userId: {}", principal.getId());
        userService.changePassword(principal.getId(), request);
        return ApiResponse.success();
    }

    /**
     * 회원 탈퇴
     */
    @Operation(summary = "회원 탈퇴", description = "현재 로그인한 사용자의 계정을 탈퇴 처리합니다.")
    @DeleteMapping("/me")
    public ApiResponse<Void> withdraw(
            @AuthenticationPrincipal CustomUserPrincipal principal) {
        log.info("[DELETE] /api/v1/users/me - userId: {}", principal.getId());
        userService.withdraw(principal.getId());
        return ApiResponse.success();
    }

    /**
     * 전체 로그아웃 (모든 기기에서 로그아웃)
     */
    @Operation(summary = "전체 로그아웃", description = "모든 기기에서 로그아웃합니다.")
    @PostMapping("/me/logout-all")
    public ApiResponse<Void> logoutAll(
            @AuthenticationPrincipal CustomUserPrincipal principal) {
        log.info("[POST] /api/v1/users/me/logout-all - userId: {}", principal.getId());
        authService.logoutAll(principal.getId());
        return ApiResponse.success();
    }

    /**
     * 이메일 중복 확인
     */
    @Operation(summary = "이메일 중복 확인", description = "이메일 사용 가능 여부를 확인합니다.")
    @GetMapping("/check-email")
    public ApiResponse<Map<String, Boolean>> checkEmail(
            @Parameter(description = "확인할 이메일") @RequestParam String email) {
        log.info("[GET] /api/v1/users/check-email - email: {}", email);
        return ApiResponse.success(Map.of("available", userService.isEmailAvailable(email)));
    }

    /**
     * 사용자명 중복 확인
     */
    @Operation(summary = "사용자명 중복 확인", description = "사용자명 사용 가능 여부를 확인합니다.")
    @GetMapping("/check-username")
    public ApiResponse<Map<String, Boolean>> checkUsername(
            @Parameter(description = "확인할 사용자명") @RequestParam String username) {
        log.info("[GET] /api/v1/users/check-username - username: {}", username);
        return ApiResponse.success(Map.of("available", userService.isUsernameAvailable(username)));
    }

    // ==================== Admin APIs ====================

    /**
     * 사용자 목록 조회 (관리자용)
     */
    @Operation(summary = "사용자 목록 조회", description = "[관리자] 전체 사용자 목록을 조회합니다.")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<PageResponse<UserResponse>> getUsers(
            @Parameter(description = "사용자 상태 필터") @RequestParam(required = false) UserStatus status,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("[GET] /api/v1/users - status: {}", status);
        Page<UserResponse> users = userService.getUsers(status, pageable);
        return ApiResponse.success(PageResponse.of(users));
    }

    /**
     * 사용자 상세 조회 (관리자용)
     */
    @Operation(summary = "사용자 상세 조회", description = "[관리자] 특정 사용자의 상세 정보를 조회합니다.")
    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserResponse> getUserById(
            @PathVariable Long userId) {
        log.info("[GET] /api/v1/users/{}", userId);
        return ApiResponse.success(userService.getUserById(userId));
    }

    /**
     * 사용자 상태 변경 (관리자용)
     */
    @Operation(summary = "사용자 상태 변경", description = "[관리자] 사용자의 상태를 변경합니다.")
    @PatchMapping("/{userId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserResponse> updateUserStatus(
            @PathVariable Long userId,
            @Parameter(description = "변경할 상태") @RequestParam UserStatus status) {
        log.info("[PATCH] /api/v1/users/{}/status - status: {}", userId, status);
        return ApiResponse.success(userService.updateUserStatus(userId, status));
    }
}

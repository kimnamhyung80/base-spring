package com.framework.springbase.domain.user.controller;

import com.framework.springbase.domain.user.dto.request.*;
import com.framework.springbase.domain.user.dto.response.TokenResponse;
import com.framework.springbase.domain.user.dto.response.UserResponse;
import com.framework.springbase.domain.user.service.AuthService;
import com.framework.springbase.global.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * ================================================================
 * 인증 Controller
 * ================================================================
 * 회원가입, 로그인, 토큰 갱신, 로그아웃 API
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Tag(name = "Auth", description = "인증 관련 API")
@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 회원가입
     */
    @Operation(summary = "회원가입", description = "새로운 사용자를 등록합니다.")
    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        log.info("[POST] /api/v1/auth/signup - email: {}", request.getEmail());
        return ApiResponse.created(authService.signUp(request));
    }

    /**
     * 로그인
     */
    @Operation(summary = "로그인", description = "이메일/사용자명과 비밀번호로 로그인합니다.")
    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {
        log.info("[POST] /api/v1/auth/login - user: {}", request.getEmailOrUsername());
        return ApiResponse.success(authService.login(request, httpRequest));
    }

    /**
     * 토큰 갱신
     */
    @Operation(summary = "토큰 갱신", description = "Refresh Token으로 새로운 Access Token을 발급받습니다.")
    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refreshToken(
            @Valid @RequestBody TokenRefreshRequest request,
            HttpServletRequest httpRequest) {
        log.info("[POST] /api/v1/auth/refresh");
        return ApiResponse.success(authService.refreshToken(request, httpRequest));
    }

    /**
     * 로그아웃
     */
    @Operation(summary = "로그아웃", description = "현재 기기에서 로그아웃합니다.")
    @PostMapping("/logout")
    public ApiResponse<Void> logout(@Valid @RequestBody TokenRefreshRequest request) {
        log.info("[POST] /api/v1/auth/logout");
        authService.logout(request.getRefreshToken());
        return ApiResponse.success();
    }
}

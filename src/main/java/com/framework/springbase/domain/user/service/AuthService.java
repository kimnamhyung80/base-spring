package com.framework.springbase.domain.user.service;

import com.framework.springbase.domain.user.dto.request.*;
import com.framework.springbase.domain.user.dto.response.TokenResponse;
import com.framework.springbase.domain.user.dto.response.UserResponse;
import com.framework.springbase.domain.user.entity.*;
import com.framework.springbase.domain.user.repository.RefreshTokenRepository;
import com.framework.springbase.domain.user.repository.UserRepository;
import com.framework.springbase.global.error.ErrorCode;
import com.framework.springbase.global.error.exception.AuthenticationException;
import com.framework.springbase.global.error.exception.BusinessException;
import com.framework.springbase.global.error.exception.EntityNotFoundException;
import com.framework.springbase.global.security.jwt.JwtTokenProvider;
import com.framework.springbase.global.security.oauth2.CustomUserPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * ================================================================
 * 인증 Service
 * ================================================================
 * 회원가입, 로그인, 토큰 갱신 등 인증 관련 비즈니스 로직
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    /**
     * 회원가입
     */
    @Transactional
    public UserResponse signUp(SignUpRequest request) {
        log.info("회원가입 시도 - email: {}", request.getEmail());

        // 이메일 중복 확인
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(ErrorCode.USER_EMAIL_DUPLICATED);
        }

        // 사용자명 중복 확인
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(ErrorCode.USER_USERNAME_DUPLICATED);
        }

        // 비밀번호 확인
        if (!request.getPassword().equals(request.getPasswordConfirm())) {
            throw new BusinessException(ErrorCode.USER_PASSWORD_MISMATCH);
        }

        // 사용자 생성
        User user = User.builder()
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .phone(request.getPhone())
                .provider(AuthProvider.LOCAL)
                .status(UserStatus.ACTIVE)
                .roles(Set.of(Role.ROLE_USER))
                .build();

        User saved = userRepository.save(user);
        log.info("회원가입 완료 - userId: {}", saved.getId());

        return UserResponse.from(saved);
    }

    /**
     * 로그인
     */
    @Transactional
    public TokenResponse login(LoginRequest request, HttpServletRequest httpRequest) {
        log.info("로그인 시도 - emailOrUsername: {}", request.getEmailOrUsername());

        // 사용자 조회
        User user = userRepository.findByEmailOrUsername(
                        request.getEmailOrUsername(), request.getEmailOrUsername())
                .orElseThrow(() -> new AuthenticationException(ErrorCode.AUTHENTICATION_FAILED));

        // 계정 잠금 확인
        if (user.isLocked()) {
            throw new AuthenticationException(ErrorCode.USER_DISABLED, 
                    "계정이 잠겼습니다. " + user.getLockedUntil() + " 이후에 다시 시도해주세요.");
        }

        // 비활성 계정 확인
        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new AuthenticationException(ErrorCode.USER_DISABLED);
        }

        try {
            // 인증
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getEmail(),
                            request.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 로그인 성공 처리
            user.updateLastLogin();

            // 토큰 생성
            String accessToken = jwtTokenProvider.createAccessToken(authentication, user.getId());
            String refreshToken = jwtTokenProvider.createRefreshToken(user.getEmail());

            // Refresh Token 저장
            saveRefreshToken(user, refreshToken, httpRequest);

            log.info("로그인 성공 - userId: {}", user.getId());

            return TokenResponse.of(
                    accessToken,
                    refreshToken,
                    jwtTokenProvider.getAccessTokenValidityInSeconds(),
                    UserResponse.from(user)
            );

        } catch (Exception e) {
            // 로그인 실패 처리
            user.increaseLoginFailCount();
            userRepository.save(user);
            log.warn("로그인 실패 - email: {}, failCount: {}", user.getEmail(), user.getLoginFailCount());
            throw new AuthenticationException(ErrorCode.AUTHENTICATION_FAILED);
        }
    }

    /**
     * 토큰 갱신
     */
    @Transactional
    public TokenResponse refreshToken(TokenRefreshRequest request, HttpServletRequest httpRequest) {
        String refreshTokenStr = request.getRefreshToken();

        // Refresh Token 유효성 검증
        if (!jwtTokenProvider.validateToken(refreshTokenStr)) {
            throw new AuthenticationException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        // DB에서 Refresh Token 조회
        RefreshToken refreshToken = refreshTokenRepository
                .findValidToken(refreshTokenStr, LocalDateTime.now())
                .orElseThrow(() -> new AuthenticationException(ErrorCode.REFRESH_TOKEN_NOT_FOUND));

        if (!refreshToken.isValid()) {
            throw new AuthenticationException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        User user = refreshToken.getUser();

        // 기존 Refresh Token 폐기
        refreshToken.revoke();

        // 새 토큰 생성
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                CustomUserPrincipal.create(user),
                null,
                CustomUserPrincipal.create(user).getAuthorities()
        );

        String newAccessToken = jwtTokenProvider.createAccessToken(authentication, user.getId());
        String newRefreshToken = jwtTokenProvider.createRefreshToken(user.getEmail());

        // 새 Refresh Token 저장
        saveRefreshToken(user, newRefreshToken, httpRequest);

        log.info("토큰 갱신 완료 - userId: {}", user.getId());

        return TokenResponse.of(
                newAccessToken,
                newRefreshToken,
                jwtTokenProvider.getAccessTokenValidityInSeconds()
        );
    }

    /**
     * 로그아웃
     */
    @Transactional
    public void logout(String refreshToken) {
        refreshTokenRepository.revokeByToken(refreshToken);
        SecurityContextHolder.clearContext();
        log.info("로그아웃 완료");
    }

    /**
     * 전체 로그아웃 (모든 기기에서 로그아웃)
     */
    @Transactional
    public void logoutAll(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException(User.class, userId));
        
        refreshTokenRepository.revokeAllByUser(user);
        SecurityContextHolder.clearContext();
        log.info("전체 로그아웃 완료 - userId: {}", userId);
    }

    // ==================== Private Methods ====================

    private void saveRefreshToken(User user, String token, HttpServletRequest request) {
        RefreshToken refreshToken = RefreshToken.builder()
                .token(token)
                .user(user)
                .expiresAt(LocalDateTime.now().plusSeconds(
                        jwtTokenProvider.getRefreshTokenValidityInSeconds()))
                .userAgent(request.getHeader("User-Agent"))
                .ipAddress(getClientIp(request))
                .build();

        refreshTokenRepository.save(refreshToken);
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}

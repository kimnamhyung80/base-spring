package com.framework.springbase.domain.user.service;

import com.framework.springbase.domain.user.dto.request.ChangePasswordRequest;
import com.framework.springbase.domain.user.dto.request.UpdateProfileRequest;
import com.framework.springbase.domain.user.dto.response.UserResponse;
import com.framework.springbase.domain.user.entity.User;
import com.framework.springbase.domain.user.entity.UserStatus;
import com.framework.springbase.domain.user.repository.UserRepository;
import com.framework.springbase.global.error.ErrorCode;
import com.framework.springbase.global.error.exception.BusinessException;
import com.framework.springbase.global.error.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * ================================================================
 * 사용자 Service
 * ================================================================
 * 사용자 정보 조회, 수정, 탈퇴 등 사용자 관련 비즈니스 로직
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 내 정보 조회
     */
    public UserResponse getMyInfo(Long userId) {
        User user = findUserById(userId);
        return UserResponse.from(user);
    }

    /**
     * 사용자 조회 (ID)
     */
    public UserResponse getUserById(Long userId) {
        User user = findUserById(userId);
        return UserResponse.from(user);
    }

    /**
     * 사용자 조회 (이메일)
     */
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(User.class, "email", email));
        return UserResponse.from(user);
    }

    /**
     * 사용자 목록 조회 (관리자용)
     */
    public Page<UserResponse> getUsers(UserStatus status, Pageable pageable) {
        Page<User> users;
        if (status != null) {
            users = userRepository.findByStatus(status, pageable);
        } else {
            users = userRepository.findAll(pageable);
        }
        return users.map(UserResponse::from);
    }

    /**
     * 활성 사용자 목록 조회
     */
    public List<UserResponse> getActiveUsers() {
        return userRepository.findByStatus(UserStatus.ACTIVE)
                .stream()
                .map(UserResponse::from)
                .toList();
    }

    /**
     * 프로필 수정
     */
    @Transactional
    public UserResponse updateProfile(Long userId, UpdateProfileRequest request) {
        User user = findUserById(userId);

        // 사용자명 변경 시 중복 확인
        if (request.getUsername() != null && 
            !request.getUsername().equals(user.getUsername())) {
            if (userRepository.existsByUsername(request.getUsername())) {
                throw new BusinessException(ErrorCode.USER_USERNAME_DUPLICATED);
            }
        }

        user.updateProfile(
                request.getName(),
                request.getUsername(),
                request.getPhone(),
                request.getProfileImageUrl()
        );

        log.info("프로필 수정 완료 - userId: {}", userId);
        return UserResponse.from(user);
    }

    /**
     * 비밀번호 변경
     */
    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = findUserById(userId);

        // 현재 비밀번호 확인
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.USER_PASSWORD_MISMATCH, "현재 비밀번호가 일치하지 않습니다.");
        }

        // 새 비밀번호 확인
        if (!request.getNewPassword().equals(request.getNewPasswordConfirm())) {
            throw new BusinessException(ErrorCode.USER_PASSWORD_MISMATCH, "새 비밀번호가 일치하지 않습니다.");
        }

        // 기존 비밀번호와 동일한지 확인
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.USER_PASSWORD_MISMATCH, "현재 비밀번호와 동일한 비밀번호로 변경할 수 없습니다.");
        }

        user.changePassword(passwordEncoder.encode(request.getNewPassword()));
        log.info("비밀번호 변경 완료 - userId: {}", userId);
    }

    /**
     * 회원 탈퇴 (소프트 삭제)
     */
    @Transactional
    public void withdraw(Long userId) {
        User user = findUserById(userId);
        user.withdraw();
        log.info("회원 탈퇴 완료 - userId: {}", userId);
    }

    /**
     * 사용자 상태 변경 (관리자용)
     */
    @Transactional
    public UserResponse updateUserStatus(Long userId, UserStatus status) {
        User user = findUserById(userId);
        user.updateStatus(status);
        log.info("사용자 상태 변경 - userId: {}, status: {}", userId, status);
        return UserResponse.from(user);
    }

    /**
     * 이메일 중복 확인
     */
    public boolean isEmailAvailable(String email) {
        return !userRepository.existsByEmail(email);
    }

    /**
     * 사용자명 중복 확인
     */
    public boolean isUsernameAvailable(String username) {
        return !userRepository.existsByUsername(username);
    }

    // ==================== Private Methods ====================

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException(User.class, userId));
    }
}

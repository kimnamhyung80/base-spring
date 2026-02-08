package com.framework.springbase.global.security.service;

import com.framework.springbase.domain.user.entity.User;
import com.framework.springbase.domain.user.entity.UserStatus;
import com.framework.springbase.domain.user.repository.UserRepository;
import com.framework.springbase.global.error.ErrorCode;
import com.framework.springbase.global.error.exception.BusinessException;
import com.framework.springbase.global.security.oauth2.CustomUserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Spring Security UserDetailsService 구현
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String emailOrUsername) throws UsernameNotFoundException {
        User user = userRepository.findByEmailOrUsername(emailOrUsername, emailOrUsername)
                .orElseThrow(() -> {
                    log.warn("User not found: {}", emailOrUsername);
                    return new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + emailOrUsername);
                });

        validateUser(user);

        return CustomUserPrincipal.create(user);
    }

    @Transactional(readOnly = true)
    public UserDetails loadUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found by id: {}", id);
                    return new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + id);
                });

        validateUser(user);

        return CustomUserPrincipal.create(user);
    }

    private void validateUser(User user) {
        if (user.getIsDeleted()) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND, "삭제된 계정입니다");
        }

        if (user.getStatus() == UserStatus.SUSPENDED) {
            throw new BusinessException(ErrorCode.USER_DISABLED, "정지된 계정입니다");
        }

        if (user.getStatus() == UserStatus.INACTIVE) {
            throw new BusinessException(ErrorCode.USER_DISABLED, "비활성화된 계정입니다");
        }

        if (user.isLocked()) {
            throw new BusinessException(ErrorCode.USER_DISABLED, 
                    "계정이 잠겼습니다. " + user.getLockedUntil() + " 이후에 다시 시도해주세요");
        }
    }
}

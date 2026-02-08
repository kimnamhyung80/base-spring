package com.framework.springbase.global.security.oauth2;

import com.framework.springbase.domain.user.entity.Role;
import com.framework.springbase.domain.user.entity.User;
import com.framework.springbase.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;

/**
 * OAuth2 사용자 정보 서비스
 * (OAuth2 설정이 있을 때만 활성화)
 */
@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "spring.security.oauth2.client.registration.google", name = "client-id")
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        log.info("OAuth2 Login attempt from provider: {}", registrationId);

        OAuth2UserInfo userInfo = OAuth2UserInfo.of(registrationId, oAuth2User.getAttributes());
        
        User user = processOAuth2User(userInfo);

        return CustomUserPrincipal.create(user, oAuth2User.getAttributes());
    }

    private User processOAuth2User(OAuth2UserInfo userInfo) {
        Optional<User> existingUser = userRepository.findByProviderAndProviderId(
                userInfo.getProvider(), userInfo.getId());

        if (existingUser.isPresent()) {
            return updateExistingUser(existingUser.get(), userInfo);
        }

        // 이메일로 기존 사용자 확인 (동일 이메일로 다른 Provider 가입 시)
        Optional<User> userByEmail = userRepository.findByEmail(userInfo.getEmail());
        if (userByEmail.isPresent()) {
            User user = userByEmail.get();
            // 기존 로컬 계정이 있으면 OAuth2 정보 연동
            user.setProvider(userInfo.getProvider());
            user.setProviderId(userInfo.getId());
            if (userInfo.getImageUrl() != null && user.getProfileImage() == null) {
                user.setProfileImage(userInfo.getImageUrl());
            }
            return userRepository.save(user);
        }

        return registerNewUser(userInfo);
    }

    private User updateExistingUser(User user, OAuth2UserInfo userInfo) {
        // 프로필 이미지만 업데이트 (이름은 사용자가 직접 수정하도록)
        if (userInfo.getImageUrl() != null) {
            user.setProfileImage(userInfo.getImageUrl());
        }
        user.updateLastLogin();
        return userRepository.save(user);
    }

    private User registerNewUser(OAuth2UserInfo userInfo) {
        User user = User.builder()
                .email(userInfo.getEmail())
                .name(userInfo.getName())
                .profileImage(userInfo.getImageUrl())
                .provider(userInfo.getProvider())
                .providerId(userInfo.getId())
                .roles(Set.of(Role.ROLE_USER))
                .build();

        log.info("New OAuth2 user registered: {}, provider: {}", userInfo.getEmail(), userInfo.getProvider());
        return userRepository.save(user);
    }
}

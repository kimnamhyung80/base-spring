package com.framework.springbase.global.security.oauth2;

import com.framework.springbase.domain.user.entity.AuthProvider;
import lombok.Builder;
import lombok.Getter;

import java.util.Map;

/**
 * OAuth2 사용자 정보 추상화
 */
@Getter
@Builder
public class OAuth2UserInfo {

    private final String id;
    private final String email;
    private final String name;
    private final String imageUrl;
    private final AuthProvider provider;
    private final Map<String, Object> attributes;

    /**
     * Provider별 사용자 정보 추출
     */
    public static OAuth2UserInfo of(String registrationId, Map<String, Object> attributes) {
        return switch (registrationId.toLowerCase()) {
            case "google" -> ofGoogle(attributes);
            case "kakao" -> ofKakao(attributes);
            case "naver" -> ofNaver(attributes);
            case "github" -> ofGithub(attributes);
            default -> throw new IllegalArgumentException("Unsupported OAuth2 provider: " + registrationId);
        };
    }

    private static OAuth2UserInfo ofGoogle(Map<String, Object> attributes) {
        return OAuth2UserInfo.builder()
                .id((String) attributes.get("sub"))
                .email((String) attributes.get("email"))
                .name((String) attributes.get("name"))
                .imageUrl((String) attributes.get("picture"))
                .provider(AuthProvider.GOOGLE)
                .attributes(attributes)
                .build();
    }

    @SuppressWarnings("unchecked")
    private static OAuth2UserInfo ofKakao(Map<String, Object> attributes) {
        Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
        Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");

        return OAuth2UserInfo.builder()
                .id(String.valueOf(attributes.get("id")))
                .email((String) kakaoAccount.get("email"))
                .name((String) profile.get("nickname"))
                .imageUrl((String) profile.get("profile_image_url"))
                .provider(AuthProvider.KAKAO)
                .attributes(attributes)
                .build();
    }

    @SuppressWarnings("unchecked")
    private static OAuth2UserInfo ofNaver(Map<String, Object> attributes) {
        Map<String, Object> response = (Map<String, Object>) attributes.get("response");

        return OAuth2UserInfo.builder()
                .id((String) response.get("id"))
                .email((String) response.get("email"))
                .name((String) response.get("name"))
                .imageUrl((String) response.get("profile_image"))
                .provider(AuthProvider.NAVER)
                .attributes(attributes)
                .build();
    }

    private static OAuth2UserInfo ofGithub(Map<String, Object> attributes) {
        return OAuth2UserInfo.builder()
                .id(String.valueOf(attributes.get("id")))
                .email((String) attributes.get("email"))
                .name((String) attributes.get("name"))
                .imageUrl((String) attributes.get("avatar_url"))
                .provider(AuthProvider.GITHUB)
                .attributes(attributes)
                .build();
    }
}

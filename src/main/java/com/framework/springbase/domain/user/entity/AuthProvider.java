package com.framework.springbase.domain.user.entity;

import com.framework.springbase.global.common.enums.BaseEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 인증 제공자 Enum (OAuth2)
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum AuthProvider implements BaseEnum {
    LOCAL("LOCAL", "로컬"),
    GOOGLE("GOOGLE", "구글"),
    KAKAO("KAKAO", "카카오"),
    NAVER("NAVER", "네이버"),
    APPLE("APPLE", "애플"),
    GITHUB("GITHUB", "깃허브");

    private final String code;
    private final String description;

    public static AuthProvider of(String code) {
        for (AuthProvider provider : values()) {
            if (provider.code.equalsIgnoreCase(code)) {
                return provider;
            }
        }
        throw new IllegalArgumentException("Unknown AuthProvider: " + code);
    }
}

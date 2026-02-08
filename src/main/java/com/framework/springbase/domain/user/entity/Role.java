package com.framework.springbase.domain.user.entity;

import com.framework.springbase.global.common.enums.BaseEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 사용자 역할 Enum
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum Role implements BaseEnum {
    ROLE_USER("USER", "일반 사용자"),
    ROLE_ADMIN("ADMIN", "관리자"),
    ROLE_MANAGER("MANAGER", "매니저"),
    ROLE_GUEST("GUEST", "게스트");

    private final String code;
    private final String description;

    public static Role of(String code) {
        for (Role role : values()) {
            if (role.code.equals(code) || role.name().equals(code)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown Role: " + code);
    }
}

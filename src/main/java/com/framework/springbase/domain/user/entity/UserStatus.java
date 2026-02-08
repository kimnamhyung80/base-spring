package com.framework.springbase.domain.user.entity;

import com.framework.springbase.global.common.enums.BaseEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 사용자 상태 Enum
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum UserStatus implements BaseEnum {
    ACTIVE("ACTIVE", "활성"),
    INACTIVE("INACTIVE", "비활성"),
    SUSPENDED("SUSPENDED", "정지"),
    PENDING("PENDING", "가입대기"),
    WITHDRAWN("WITHDRAWN", "탈퇴");

    private final String code;
    private final String description;

    public static UserStatus of(String code) {
        for (UserStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown UserStatus: " + code);
    }
}

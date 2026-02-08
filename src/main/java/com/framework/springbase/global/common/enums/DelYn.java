package com.framework.springbase.global.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 삭제 여부 Enum
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum DelYn implements BaseEnum {
    Y("Y", "삭제됨"),
    N("N", "정상");

    private final String code;
    private final String description;

    public boolean isDeleted() {
        return this == Y;
    }

    public static DelYn of(String code) {
        for (DelYn value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown DelYn code: " + code);
    }

    public static DelYn of(boolean deleted) {
        return deleted ? Y : N;
    }
}

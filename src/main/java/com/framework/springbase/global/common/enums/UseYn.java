package com.framework.springbase.global.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 사용 여부 Enum
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum UseYn implements BaseEnum {
    Y("Y", "사용"),
    N("N", "미사용");

    private final String code;
    private final String description;

    public boolean isUsed() {
        return this == Y;
    }

    public static UseYn of(String code) {
        for (UseYn value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown UseYn code: " + code);
    }

    public static UseYn of(boolean used) {
        return used ? Y : N;
    }
}

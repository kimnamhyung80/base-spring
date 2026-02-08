package com.framework.springbase.global.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * ================================================================
 * 상태 공통 Enum
 * ================================================================
 * 범용 상태 코드 (게시물, 주문, 작업 등)
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum Status implements BaseEnum {
    DRAFT("DRAFT", "임시저장"),
    ACTIVE("ACTIVE", "활성"),
    INACTIVE("INACTIVE", "비활성"),
    PENDING("PENDING", "대기중"),
    APPROVED("APPROVED", "승인"),
    REJECTED("REJECTED", "거절"),
    COMPLETED("COMPLETED", "완료"),
    CANCELLED("CANCELLED", "취소"),
    DELETED("DELETED", "삭제됨");

    private final String code;
    private final String description;

    public static Status of(String code) {
        for (Status value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown Status code: " + code);
    }
}

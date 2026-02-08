package com.framework.springbase.global.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ================================================================
 * 공통 Base DTO (선택적 사용)
 * ================================================================
 * 응답 DTO에서 공통 필드가 필요할 때 상속
 * 
 * [사용 가이드]
 * - 상속이 필요 없으면 사용하지 않아도 됨
 * - record나 일반 class로 DTO 생성 가능
 * - N+1 문제와 무관 (DTO는 단순 데이터 전송 객체)
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Getter
@SuperBuilder
@NoArgsConstructor
public abstract class BaseDto implements Serializable {

    @Schema(description = "생성일시")
    protected LocalDateTime createdAt;

    @Schema(description = "수정일시")
    protected LocalDateTime updatedAt;

    @Schema(description = "생성자")
    protected String createdBy;

    @Schema(description = "수정자")
    protected String updatedBy;

    protected BaseDto(LocalDateTime createdAt, LocalDateTime updatedAt, 
                      String createdBy, String updatedBy) {
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
    }
}

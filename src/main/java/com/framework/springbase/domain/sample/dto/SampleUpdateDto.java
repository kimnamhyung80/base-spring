package com.framework.springbase.domain.sample.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * ================================================================
 * Sample 수정 요청 DTO
 * ================================================================
 */
@Schema(description = "Sample 수정 요청")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SampleUpdateDto {

    @Schema(description = "제목", example = "수정된 제목")
    @Size(max = 200, message = "제목은 200자 이내로 입력해주세요")
    private String title;

    @Schema(description = "내용", example = "수정된 내용")
    private String content;
}

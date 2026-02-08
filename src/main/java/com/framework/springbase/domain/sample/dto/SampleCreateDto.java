package com.framework.springbase.domain.sample.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * ================================================================
 * Sample 생성 요청 DTO
 * ================================================================
 */
@Schema(description = "Sample 생성 요청")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SampleCreateDto {

    @Schema(description = "제목", required = true, example = "제목입니다")
    @NotBlank(message = "제목은 필수입니다")
    @Size(max = 200, message = "제목은 200자 이내로 입력해주세요")
    private String title;

    @Schema(description = "내용", example = "내용입니다")
    private String content;

    @Schema(description = "작성자", example = "홍길동")
    @Size(max = 100, message = "작성자는 100자 이내로 입력해주세요")
    private String author;
}

package com.framework.springbase.domain.sample.dto;

import com.framework.springbase.global.common.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ================================================================
 * Sample 검색 조건 DTO
 * ================================================================
 */
@Schema(description = "Sample 검색 조건")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SampleSearchDto {

    @Schema(description = "검색어 (제목, 내용)")
    private String keyword;

    @Schema(description = "작성자")
    private String author;

    @Schema(description = "상태")
    private Status status;
}

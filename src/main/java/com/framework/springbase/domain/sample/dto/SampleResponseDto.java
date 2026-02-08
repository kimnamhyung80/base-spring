package com.framework.springbase.domain.sample.dto;

import com.framework.springbase.domain.sample.entity.Sample;
import com.framework.springbase.global.common.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

/**
 * ================================================================
 * Sample 응답 DTO
 * ================================================================
 * BaseDto 상속 없이 직접 정의 (N+1 문제와 무관)
 * 필요시 BaseDto 상속하여 사용 가능
 * ================================================================
 */
@Schema(description = "Sample 응답")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SampleResponseDto {

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "제목")
    private String title;

    @Schema(description = "내용")
    private String content;

    @Schema(description = "작성자")
    private String author;

    @Schema(description = "조회수")
    private Integer viewCount;

    @Schema(description = "상태")
    private Status status;

    @Schema(description = "상태명")
    private String statusName;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;

    /**
     * Entity -> DTO 변환
     */
    public static SampleResponseDto from(Sample entity) {
        return SampleResponseDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .author(entity.getAuthor())
                .viewCount(entity.getViewCount())
                .status(entity.getStatus())
                .statusName(entity.getStatus() != null ? entity.getStatus().getDescription() : null)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

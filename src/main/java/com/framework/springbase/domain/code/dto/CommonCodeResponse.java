package com.framework.springbase.domain.code.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.framework.springbase.domain.code.entity.CommonCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ================================================================
 * 공통코드 응답 DTO
 * ================================================================
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "공통코드 응답")
public class CommonCodeResponse {

    @Schema(description = "코드 ID")
    private Long id;

    @Schema(description = "그룹 코드", example = "USER_STATUS")
    private String groupCode;

    @Schema(description = "그룹명", example = "사용자 상태")
    private String groupName;

    @Schema(description = "코드", example = "ACTIVE")
    private String code;

    @Schema(description = "코드명", example = "활성")
    private String name;

    @Schema(description = "값", example = "Y")
    private String value;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "상위 코드")
    private String parentCode;

    @Schema(description = "정렬순서")
    private Integer sortOrder;

    @Schema(description = "추가값1")
    private String extraValue1;

    @Schema(description = "추가값2")
    private String extraValue2;

    @Schema(description = "추가값3")
    private String extraValue3;

    /**
     * Entity → Response 변환 (전체)
     */
    public static CommonCodeResponse from(CommonCode entity) {
        return CommonCodeResponse.builder()
                .id(entity.getId())
                .groupCode(entity.getGroup().getGroupCode())
                .groupName(entity.getGroup().getGroupName())
                .code(entity.getCode())
                .name(entity.getName())
                .value(entity.getValue())
                .description(entity.getDescription())
                .parentCode(entity.getParentCode())
                .sortOrder(entity.getSortOrder())
                .extraValue1(entity.getExtraValue1())
                .extraValue2(entity.getExtraValue2())
                .extraValue3(entity.getExtraValue3())
                .build();
    }

    /**
     * Entity → Response 변환 (간략 - 셀렉트박스용)
     */
    public static CommonCodeResponse simple(CommonCode entity) {
        return CommonCodeResponse.builder()
                .code(entity.getCode())
                .name(entity.getName())
                .value(entity.getValue())
                .build();
    }
}

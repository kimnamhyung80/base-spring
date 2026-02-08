package com.framework.springbase.domain.user.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자 프로필 수정 요청 DTO
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "프로필 수정 요청")
public class UpdateProfileRequest {

    @Size(min = 2, max = 50, message = "이름은 2~50자 사이여야 합니다")
    @Schema(description = "이름", example = "홍길동")
    private String name;

    @Size(min = 3, max = 20, message = "사용자명은 3~20자 사이여야 합니다")
    @Pattern(regexp = "^[a-zA-Z0-9_]*$", message = "사용자명은 영문, 숫자, 밑줄만 허용됩니다")
    @Schema(description = "사용자명", example = "john_doe")
    private String username;

    @Pattern(regexp = "^01[0-9]-?[0-9]{3,4}-?[0-9]{4}$", message = "올바른 휴대폰 번호 형식이 아닙니다")
    @Schema(description = "휴대폰 번호", example = "010-1234-5678")
    private String phone;

    @Size(max = 500, message = "프로필 이미지 URL은 500자 이하여야 합니다")
    @Schema(description = "프로필 이미지 URL")
    private String profileImageUrl;
}

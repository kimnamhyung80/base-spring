package com.framework.springbase.domain.user.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.framework.springbase.domain.user.entity.AuthProvider;
import com.framework.springbase.domain.user.entity.Role;
import com.framework.springbase.domain.user.entity.User;
import com.framework.springbase.domain.user.entity.UserStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 사용자 응답 DTO
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "사용자 정보 응답")
public class UserResponse {

    @Schema(description = "사용자 ID")
    private Long id;

    @Schema(description = "이메일")
    private String email;

    @Schema(description = "사용자명")
    private String username;

    @Schema(description = "이름")
    private String name;

    @Schema(description = "휴대폰 번호")
    private String phone;

    @Schema(description = "프로필 이미지 URL")
    private String profileImage;

    @Schema(description = "인증 제공자")
    private AuthProvider provider;

    @Schema(description = "사용자 상태")
    private UserStatus status;

    @Schema(description = "역할 목록")
    private Set<String> roles;

    @Schema(description = "마지막 로그인 일시")
    private LocalDateTime lastLoginAt;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    public static UserResponse from(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .name(user.getName())
                .phone(user.getPhone())
                .profileImage(user.getProfileImage())
                .provider(user.getProvider())
                .status(user.getStatus())
                .roles(user.getRoles().stream()
                        .map(Role::name)
                        .collect(Collectors.toSet()))
                .lastLoginAt(user.getLastLoginAt())
                .createdAt(user.getCreatedAt())
                .build();
    }

    // 간략한 정보만 반환 (목록용)
    public static UserResponse simple(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .name(user.getName())
                .profileImage(user.getProfileImage())
                .status(user.getStatus())
                .build();
    }
}

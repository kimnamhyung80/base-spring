package com.framework.springbase.global.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.framework.springbase.global.common.code.ResultCode;

import java.time.LocalDateTime;

/**
 * ================================================================
 * 통합 API 응답 형식
 * ================================================================
 * 모든 API 응답은 이 형식을 따름
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private final boolean success;
    private final String code;
    private final String message;
    private final T data;
    private final ErrorDetails error;
    private final LocalDateTime timestamp;

    // ========================================================================
    // Constructor (Private - Builder 사용)
    // ========================================================================
    private ApiResponse(boolean success, String code, String message, T data, ErrorDetails error) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
        this.error = error;
        this.timestamp = LocalDateTime.now();
    }

    // ========================================================================
    // Getters
    // ========================================================================
    public boolean isSuccess() { return success; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public ErrorDetails getError() { return error; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // ========================================================================
    // 성공 응답
    // ========================================================================
    
    /**
     * 성공 응답 (데이터 포함)
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(), 
                ResultCode.SUCCESS.getMessage(), data, null);
    }

    /**
     * 성공 응답 (데이터 + 커스텀 메시지)
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(), message, data, null);
    }

    /**
     * 성공 응답 (데이터 없음)
     */
    public static ApiResponse<Void> success() {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(), 
                ResultCode.SUCCESS.getMessage(), null, null);
    }

    /**
     * 성공 응답 (메시지만)
     */
    public static ApiResponse<Void> successMessage(String message) {
        return new ApiResponse<>(true, ResultCode.SUCCESS.getCode(), message, null, null);
    }

    /**
     * 생성 성공 응답 (201 Created)
     */
    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, ResultCode.SUCCESS_CREATE.getCode(), 
                ResultCode.SUCCESS_CREATE.getMessage(), data, null);
    }

    /**
     * 생성 성공 응답 (커스텀 메시지)
     */
    public static <T> ApiResponse<T> created(T data, String message) {
        return new ApiResponse<>(true, ResultCode.SUCCESS_CREATE.getCode(), message, data, null);
    }

    // ========================================================================
    // 에러 응답
    // ========================================================================

    /**
     * 에러 응답 (코드 + 메시지)
     */
    public static <T> ApiResponse<T> error(String code, String message) {
        return new ApiResponse<>(false, code, message, null, 
                new ErrorDetails(code, message, null));
    }

    /**
     * 에러 응답 (코드 + 메시지 + 상세)
     */
    public static <T> ApiResponse<T> error(String code, String message, Object details) {
        return new ApiResponse<>(false, code, message, null, 
                new ErrorDetails(code, message, details));
    }

    // ========================================================================
    // ResultCode 기반 응답
    // ========================================================================

    /**
     * ResultCode 기반 성공 응답 (데이터 포함)
     */
    public static <T> ApiResponse<T> of(ResultCode resultCode, T data) {
        if (resultCode.isSuccess()) {
            return new ApiResponse<>(true, resultCode.getCode(), 
                    resultCode.getMessage(), data, null);
        }
        return new ApiResponse<>(false, resultCode.getCode(), 
                resultCode.getMessage(), null, 
                new ErrorDetails(resultCode.getCode(), resultCode.getMessage(), null));
    }

    /**
     * ResultCode 기반 응답 (데이터 없음)
     */
    public static ApiResponse<Void> of(ResultCode resultCode) {
        if (resultCode.isSuccess()) {
            return new ApiResponse<>(true, resultCode.getCode(), 
                    resultCode.getMessage(), null, null);
        }
        return new ApiResponse<>(false, resultCode.getCode(), 
                resultCode.getMessage(), null, 
                new ErrorDetails(resultCode.getCode(), resultCode.getMessage(), null));
    }

    /**
     * ResultCode 기반 에러 응답 (상세 정보)
     */
    public static <T> ApiResponse<T> ofError(ResultCode resultCode, Object details) {
        return new ApiResponse<>(false, resultCode.getCode(), 
                resultCode.getMessage(), null, 
                new ErrorDetails(resultCode.getCode(), resultCode.getMessage(), details));
    }

    // ========================================================================
    // ErrorDetails Inner Class
    // ========================================================================
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ErrorDetails {
        private final String code;
        private final String message;
        private final Object details;

        public ErrorDetails(String code, String message, Object details) {
            this.code = code;
            this.message = message;
            this.details = details;
        }

        public String getCode() { return code; }
        public String getMessage() { return message; }
        public Object getDetails() { return details; }
    }
}

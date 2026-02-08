package com.framework.springbase.global.error;

import com.framework.springbase.global.common.code.ResultCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * ================================================================
 * 에러 코드 정의
 * ================================================================
 * GlobalExceptionHandler에서 사용하는 에러 코드
 * 
 * 상세 코드는 ResultCode 참조
 * @see com.framework.springbase.global.common.code.ResultCode
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // ========================================================================
    // Common Errors (C)
    // ========================================================================
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C401", "입력값이 올바르지 않습니다"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C450", "지원하지 않는 HTTP 메서드입니다"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C500", "서버 내부 오류가 발생했습니다"),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "C402", "입력값의 타입이 올바르지 않습니다"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "C431", "접근이 거부되었습니다"),
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "C440", "요청한 리소스를 찾을 수 없습니다"),
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "C400", "잘못된 요청입니다"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "C410", "인증이 필요합니다"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "C430", "접근이 거부되었습니다"),

    // ========================================================================
    // Authentication Errors (A)
    // ========================================================================
    AUTHENTICATION_FAILED(HttpStatus.UNAUTHORIZED, "A001", "인증에 실패했습니다"),
    TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "A002", "토큰이 만료되었습니다"),
    TOKEN_INVALID(HttpStatus.UNAUTHORIZED, "A003", "유효하지 않은 토큰입니다"),
    REFRESH_TOKEN_NOT_FOUND(HttpStatus.UNAUTHORIZED, "A010", "리프레시 토큰을 찾을 수 없습니다"),
    REFRESH_TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "A011", "리프레시 토큰이 만료되었습니다"),

    // ========================================================================
    // User Errors (U)
    // ========================================================================
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U001", "사용자를 찾을 수 없습니다"),
    USER_EMAIL_DUPLICATED(HttpStatus.CONFLICT, "U002", "이미 사용 중인 이메일입니다"),
    USER_USERNAME_DUPLICATED(HttpStatus.CONFLICT, "U003", "이미 사용 중인 사용자명입니다"),
    USER_PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "U004", "비밀번호가 일치하지 않습니다"),
    USER_DISABLED(HttpStatus.FORBIDDEN, "U010", "비활성화된 계정입니다"),
    USER_LOCKED(HttpStatus.FORBIDDEN, "U011", "잠긴 계정입니다"),

    // ========================================================================
    // Business Errors (B)
    // ========================================================================
    BUSINESS_EXCEPTION(HttpStatus.BAD_REQUEST, "B001", "비즈니스 로직 오류가 발생했습니다"),
    DUPLICATE_RESOURCE(HttpStatus.CONFLICT, "B002", "이미 존재하는 리소스입니다"),
    OPERATION_NOT_PERMITTED(HttpStatus.FORBIDDEN, "B003", "허용되지 않은 작업입니다"),

    // ========================================================================
    // Data Errors (D)
    // ========================================================================
    DATA_NOT_FOUND(HttpStatus.NOT_FOUND, "D001", "데이터를 찾을 수 없습니다"),
    DATA_INTEGRITY_VIOLATION(HttpStatus.CONFLICT, "D002", "데이터 무결성 위반입니다"),

    // ========================================================================
    // External Errors (E)
    // ========================================================================
    EXTERNAL_API_FAILED(HttpStatus.BAD_GATEWAY, "E001", "외부 API 호출에 실패했습니다"),
    EXTERNAL_API_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "E002", "외부 API 응답 시간 초과");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    /**
     * ResultCode로 변환
     */
    public ResultCode toResultCode() {
        return switch (this) {
            case INVALID_INPUT_VALUE -> ResultCode.INVALID_INPUT_VALUE;
            case METHOD_NOT_ALLOWED -> ResultCode.METHOD_NOT_ALLOWED;
            case INTERNAL_SERVER_ERROR -> ResultCode.INTERNAL_ERROR;
            case ACCESS_DENIED -> ResultCode.ACCESS_DENIED;
            case RESOURCE_NOT_FOUND -> ResultCode.NOT_FOUND;
            case AUTHENTICATION_FAILED -> ResultCode.AUTH_FAILED;
            case TOKEN_EXPIRED -> ResultCode.AUTH_TOKEN_EXPIRED;
            case TOKEN_INVALID -> ResultCode.AUTH_TOKEN_INVALID;
            case USER_NOT_FOUND -> ResultCode.USER_NOT_FOUND;
            case USER_EMAIL_DUPLICATED -> ResultCode.USER_EMAIL_DUPLICATED;
            case USER_USERNAME_DUPLICATED -> ResultCode.USER_USERNAME_DUPLICATED;
            case USER_PASSWORD_MISMATCH -> ResultCode.USER_PASSWORD_MISMATCH;
            default -> ResultCode.BUSINESS_ERROR;
        };
    }
}

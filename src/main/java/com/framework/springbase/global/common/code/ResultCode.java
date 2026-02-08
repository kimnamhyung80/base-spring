package com.framework.springbase.global.common.code;

import org.springframework.http.HttpStatus;

/**
 * ================================================================
 * API 결과 코드 정의 (성공 + 실패)
 * ================================================================
 * 
 * 코드 체계 (4자리):
 * - S: Success (성공)
 * - C: Common (공통 에러)
 * - A: Authentication (인증/인가)
 * - U: User (사용자)
 * - B: Business (비즈니스)
 * - D: Data (데이터/DB)
 * - E: External (외부 연동)
 * - V: Validation (검증)
 * - F: File (파일)
 * 
 * 코드 규칙:
 * - 접두어(1자리) + 숫자(4자리)
 * - 예: S0000 (성공), U0001 (사용자 없음)
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
public enum ResultCode {

    // ========================================================================
    // SUCCESS (S) - 2xx
    // ========================================================================
    
    // 200 OK (S0000 ~ S0999)
    SUCCESS(HttpStatus.OK, "S0000", "성공"),
    SUCCESS_SELECT(HttpStatus.OK, "S0001", "조회 성공"),
    SUCCESS_UPDATE(HttpStatus.OK, "S0002", "수정 성공"),
    SUCCESS_DELETE(HttpStatus.OK, "S0003", "삭제 성공"),
    SUCCESS_LOGIN(HttpStatus.OK, "S0010", "로그인 성공"),
    SUCCESS_LOGOUT(HttpStatus.OK, "S0011", "로그아웃 성공"),
    SUCCESS_TOKEN_REFRESH(HttpStatus.OK, "S0012", "토큰 갱신 성공"),
    SUCCESS_PASSWORD_CHANGE(HttpStatus.OK, "S0020", "비밀번호 변경 성공"),
    SUCCESS_PROFILE_UPDATE(HttpStatus.OK, "S0021", "프로필 수정 성공"),
    SUCCESS_EMAIL_VERIFY(HttpStatus.OK, "S0030", "이메일 인증 성공"),
    SUCCESS_PHONE_VERIFY(HttpStatus.OK, "S0031", "휴대폰 인증 성공"),
    
    // 201 Created (S1000 ~ S1999)
    SUCCESS_CREATE(HttpStatus.CREATED, "S1000", "생성 성공"),
    SUCCESS_SIGNUP(HttpStatus.CREATED, "S1001", "회원가입 성공"),
    SUCCESS_FILE_UPLOAD(HttpStatus.CREATED, "S1010", "파일 업로드 성공"),
    
    // 202 Accepted (S2000 ~ S2999)
    SUCCESS_ACCEPTED(HttpStatus.ACCEPTED, "S2000", "요청 접수됨"),
    SUCCESS_ASYNC_PROCESSING(HttpStatus.ACCEPTED, "S2001", "비동기 처리 시작됨"),
    
    // 204 No Content (S3000 ~ S3999)
    SUCCESS_NO_CONTENT(HttpStatus.NO_CONTENT, "S3000", "성공 (데이터 없음)"),

    // ========================================================================
    // COMMON ERRORS (C) - 4xx/5xx (C0000 ~ C9999)
    // ========================================================================
    
    // 400 Bad Request (C4000 ~ C4099)
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "C4000", "잘못된 요청입니다"),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C4001", "입력값이 올바르지 않습니다"),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "C4002", "입력값의 타입이 올바르지 않습니다"),
    MISSING_PARAMETER(HttpStatus.BAD_REQUEST, "C4003", "필수 파라미터가 누락되었습니다"),
    INVALID_JSON_FORMAT(HttpStatus.BAD_REQUEST, "C4004", "JSON 형식이 올바르지 않습니다"),
    INVALID_DATE_FORMAT(HttpStatus.BAD_REQUEST, "C4005", "날짜 형식이 올바르지 않습니다"),
    REQUEST_BODY_MISSING(HttpStatus.BAD_REQUEST, "C4006", "요청 본문이 없습니다"),
    
    // 401 Unauthorized (C4100 ~ C4199)
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "C4100", "인증이 필요합니다"),
    
    // 403 Forbidden (C4300 ~ C4399)
    FORBIDDEN(HttpStatus.FORBIDDEN, "C4300", "접근이 거부되었습니다"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "C4301", "권한이 없습니다"),
    IP_BLOCKED(HttpStatus.FORBIDDEN, "C4302", "차단된 IP입니다"),
    
    // 404 Not Found (C4400 ~ C4499)
    NOT_FOUND(HttpStatus.NOT_FOUND, "C4400", "요청한 리소스를 찾을 수 없습니다"),
    ENDPOINT_NOT_FOUND(HttpStatus.NOT_FOUND, "C4401", "존재하지 않는 API입니다"),
    
    // 405 Method Not Allowed (C4500 ~ C4599)
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C4500", "지원하지 않는 HTTP 메서드입니다"),
    
    // 409 Conflict (C4900 ~ C4999)
    CONFLICT(HttpStatus.CONFLICT, "C4900", "리소스 충돌이 발생했습니다"),
    DUPLICATE_RESOURCE(HttpStatus.CONFLICT, "C4901", "이미 존재하는 리소스입니다"),
    
    // 429 Too Many Requests (C4290)
    TOO_MANY_REQUESTS(HttpStatus.TOO_MANY_REQUESTS, "C4290", "요청이 너무 많습니다. 잠시 후 다시 시도해주세요"),
    
    // 500 Internal Server Error (C5000 ~ C5099)
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C5000", "서버 내부 오류가 발생했습니다"),
    UNEXPECTED_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C5001", "예상치 못한 오류가 발생했습니다"),
    
    // 503 Service Unavailable (C5030 ~ C5039)
    SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "C5030", "서비스를 일시적으로 사용할 수 없습니다"),

    // ========================================================================
    // AUTHENTICATION ERRORS (A) - A0000 ~ A9999
    // ========================================================================
    
    // 인증 실패 (A0000 ~ A0999)
    AUTH_FAILED(HttpStatus.UNAUTHORIZED, "A0001", "인증에 실패했습니다"),
    AUTH_CREDENTIALS_INVALID(HttpStatus.UNAUTHORIZED, "A0002", "아이디 또는 비밀번호가 올바르지 않습니다"),
    
    // 토큰 관련 (A1000 ~ A1999)
    AUTH_TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "A1001", "토큰이 만료되었습니다"),
    AUTH_TOKEN_INVALID(HttpStatus.UNAUTHORIZED, "A1002", "유효하지 않은 토큰입니다"),
    AUTH_TOKEN_MALFORMED(HttpStatus.UNAUTHORIZED, "A1003", "토큰 형식이 올바르지 않습니다"),
    AUTH_TOKEN_UNSUPPORTED(HttpStatus.UNAUTHORIZED, "A1004", "지원하지 않는 토큰입니다"),
    AUTH_TOKEN_SIGNATURE_INVALID(HttpStatus.UNAUTHORIZED, "A1005", "토큰 서명이 올바르지 않습니다"),
    
    // 리프레시 토큰 (A2000 ~ A2999)
    AUTH_REFRESH_TOKEN_NOT_FOUND(HttpStatus.UNAUTHORIZED, "A2001", "리프레시 토큰을 찾을 수 없습니다"),
    AUTH_REFRESH_TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "A2002", "리프레시 토큰이 만료되었습니다"),
    AUTH_REFRESH_TOKEN_REVOKED(HttpStatus.UNAUTHORIZED, "A2003", "리프레시 토큰이 폐기되었습니다"),
    AUTH_REFRESH_TOKEN_MISMATCH(HttpStatus.UNAUTHORIZED, "A2004", "리프레시 토큰이 일치하지 않습니다"),
    
    // OAuth2 (A3000 ~ A3999)
    AUTH_OAUTH2_FAILED(HttpStatus.UNAUTHORIZED, "A3001", "OAuth2 인증에 실패했습니다"),
    AUTH_OAUTH2_EMAIL_NOT_FOUND(HttpStatus.BAD_REQUEST, "A3002", "OAuth2 이메일 정보를 가져올 수 없습니다"),
    AUTH_OAUTH2_PROVIDER_NOT_SUPPORTED(HttpStatus.BAD_REQUEST, "A3003", "지원하지 않는 OAuth2 제공자입니다"),

    // ========================================================================
    // USER ERRORS (U) - U0000 ~ U9999
    // ========================================================================
    
    // 사용자 조회 (U0000 ~ U0999)
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U0001", "사용자를 찾을 수 없습니다"),
    USER_ALREADY_EXISTS(HttpStatus.CONFLICT, "U0002", "이미 존재하는 사용자입니다"),
    
    // 중복 (U1000 ~ U1999)
    USER_EMAIL_DUPLICATED(HttpStatus.CONFLICT, "U1001", "이미 사용 중인 이메일입니다"),
    USER_USERNAME_DUPLICATED(HttpStatus.CONFLICT, "U1002", "이미 사용 중인 사용자명입니다"),
    USER_PHONE_DUPLICATED(HttpStatus.CONFLICT, "U1003", "이미 사용 중인 전화번호입니다"),
    
    // 비밀번호 (U2000 ~ U2999)
    USER_PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "U2001", "비밀번호가 일치하지 않습니다"),
    USER_PASSWORD_SAME_AS_OLD(HttpStatus.BAD_REQUEST, "U2002", "새 비밀번호가 기존과 동일합니다"),
    USER_PASSWORD_TOO_WEAK(HttpStatus.BAD_REQUEST, "U2003", "비밀번호가 보안 요구사항을 충족하지 않습니다"),
    USER_PASSWORD_RECENTLY_USED(HttpStatus.BAD_REQUEST, "U2004", "최근에 사용한 비밀번호입니다"),
    
    // 계정 상태 (U3000 ~ U3999)
    USER_DISABLED(HttpStatus.FORBIDDEN, "U3001", "비활성화된 계정입니다"),
    USER_LOCKED(HttpStatus.FORBIDDEN, "U3002", "잠긴 계정입니다"),
    USER_PENDING(HttpStatus.FORBIDDEN, "U3003", "승인 대기 중인 계정입니다"),
    USER_WITHDRAWN(HttpStatus.GONE, "U3004", "탈퇴한 계정입니다"),
    USER_SUSPENDED(HttpStatus.FORBIDDEN, "U3005", "정지된 계정입니다"),
    
    // 로그인 (U4000 ~ U4999)
    USER_LOGIN_LOCKED(HttpStatus.FORBIDDEN, "U4001", "로그인 시도 횟수 초과로 계정이 잠겼습니다"),
    USER_LOGIN_REQUIRED_2FA(HttpStatus.FORBIDDEN, "U4002", "2단계 인증이 필요합니다"),

    // ========================================================================
    // VALIDATION ERRORS (V) - V0000 ~ V9999
    // ========================================================================
    
    // 일반 검증 (V0000 ~ V0999)
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "V0001", "유효성 검사에 실패했습니다"),
    VALIDATION_FIELD_REQUIRED(HttpStatus.BAD_REQUEST, "V0002", "필수 입력값이 누락되었습니다"),
    VALIDATION_FIELD_SIZE(HttpStatus.BAD_REQUEST, "V0003", "입력값 길이가 올바르지 않습니다"),
    
    // 형식 검증 (V1000 ~ V1999)
    VALIDATION_EMAIL_FORMAT(HttpStatus.BAD_REQUEST, "V1001", "이메일 형식이 올바르지 않습니다"),
    VALIDATION_PASSWORD_WEAK(HttpStatus.BAD_REQUEST, "V1002", "비밀번호가 보안 요구사항을 충족하지 않습니다"),
    VALIDATION_PHONE_FORMAT(HttpStatus.BAD_REQUEST, "V1003", "전화번호 형식이 올바르지 않습니다"),
    VALIDATION_DATE_FORMAT(HttpStatus.BAD_REQUEST, "V1004", "날짜 형식이 올바르지 않습니다"),
    VALIDATION_URL_FORMAT(HttpStatus.BAD_REQUEST, "V1005", "URL 형식이 올바르지 않습니다"),
    
    // 파일 검증 (V2000 ~ V2999)
    VALIDATION_FILE_SIZE(HttpStatus.BAD_REQUEST, "V2001", "파일 크기가 제한을 초과했습니다"),
    VALIDATION_FILE_TYPE(HttpStatus.BAD_REQUEST, "V2002", "허용되지 않는 파일 형식입니다"),
    VALIDATION_FILE_EMPTY(HttpStatus.BAD_REQUEST, "V2003", "파일이 비어있습니다"),
    VALIDATION_FILE_NAME(HttpStatus.BAD_REQUEST, "V2004", "파일명이 올바르지 않습니다"),

    // ========================================================================
    // BUSINESS ERRORS (B) - B0000 ~ B9999
    // ========================================================================
    
    // 일반 비즈니스 (B0000 ~ B0999)
    BUSINESS_ERROR(HttpStatus.BAD_REQUEST, "B0001", "비즈니스 로직 오류가 발생했습니다"),
    BUSINESS_NOT_PERMITTED(HttpStatus.FORBIDDEN, "B0002", "허용되지 않은 작업입니다"),
    BUSINESS_ALREADY_PROCESSED(HttpStatus.CONFLICT, "B0003", "이미 처리된 요청입니다"),
    BUSINESS_STATE_INVALID(HttpStatus.BAD_REQUEST, "B0004", "현재 상태에서는 해당 작업을 수행할 수 없습니다"),
    BUSINESS_LIMIT_EXCEEDED(HttpStatus.BAD_REQUEST, "B0005", "제한 횟수를 초과했습니다"),
    BUSINESS_PRECONDITION_FAILED(HttpStatus.BAD_REQUEST, "B0006", "사전 조건을 충족하지 않습니다"),

    // ========================================================================
    // DATA ERRORS (D) - D0000 ~ D9999
    // ========================================================================
    
    // 데이터 조회 (D0000 ~ D0999)
    DATA_NOT_FOUND(HttpStatus.NOT_FOUND, "D0001", "데이터를 찾을 수 없습니다"),
    
    // 데이터 무결성 (D1000 ~ D1999)
    DATA_INTEGRITY_VIOLATION(HttpStatus.CONFLICT, "D1001", "데이터 무결성 위반입니다"),
    DATA_DUPLICATE_KEY(HttpStatus.CONFLICT, "D1002", "중복된 키가 존재합니다"),
    DATA_FOREIGN_KEY_VIOLATION(HttpStatus.CONFLICT, "D1003", "외래키 제약조건 위반입니다"),
    
    // 동시성 (D2000 ~ D2999)
    DATA_OPTIMISTIC_LOCK(HttpStatus.CONFLICT, "D2001", "데이터가 다른 사용자에 의해 수정되었습니다"),
    DATA_PESSIMISTIC_LOCK(HttpStatus.CONFLICT, "D2002", "데이터가 잠겨있습니다"),
    
    // 연결 (D3000 ~ D3999)
    DATA_CONNECTION_FAILED(HttpStatus.SERVICE_UNAVAILABLE, "D3001", "데이터베이스 연결에 실패했습니다"),
    DATA_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "D3002", "데이터베이스 응답 시간 초과"),

    // ========================================================================
    // EXTERNAL ERRORS (E) - E0000 ~ E9999
    // ========================================================================
    
    // 외부 API (E0000 ~ E0999)
    EXTERNAL_API_FAILED(HttpStatus.BAD_GATEWAY, "E0001", "외부 API 호출에 실패했습니다"),
    EXTERNAL_API_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "E0002", "외부 API 응답 시간 초과"),
    EXTERNAL_API_INVALID_RESPONSE(HttpStatus.BAD_GATEWAY, "E0003", "외부 API 응답이 올바르지 않습니다"),
    
    // 외부 서비스 (E1000 ~ E1999)
    EXTERNAL_SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "E1001", "외부 서비스를 사용할 수 없습니다"),
    EXTERNAL_REDIS_FAILED(HttpStatus.SERVICE_UNAVAILABLE, "E1010", "Redis 연결에 실패했습니다"),
    EXTERNAL_REDIS_TIMEOUT(HttpStatus.GATEWAY_TIMEOUT, "E1011", "Redis 응답 시간 초과"),
    EXTERNAL_SMS_FAILED(HttpStatus.BAD_GATEWAY, "E1020", "SMS 발송에 실패했습니다"),
    EXTERNAL_EMAIL_FAILED(HttpStatus.BAD_GATEWAY, "E1021", "이메일 발송에 실패했습니다"),
    
    // 파일/스토리지 (E2000 ~ E2999)
    EXTERNAL_FILE_UPLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "E2001", "파일 업로드에 실패했습니다"),
    EXTERNAL_FILE_DOWNLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "E2002", "파일 다운로드에 실패했습니다"),
    EXTERNAL_STORAGE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "E2003", "스토리지 서비스를 사용할 수 없습니다");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    ResultCode(HttpStatus httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

    // Getters
    public HttpStatus getHttpStatus() { return httpStatus; }
    public String getCode() { return code; }
    public String getMessage() { return message; }

    /**
     * HTTP 상태 코드 반환
     */
    public int getStatus() {
        return httpStatus.value();
    }

    /**
     * 성공 여부 확인
     */
    public boolean isSuccess() {
        return code.startsWith("S");
    }

    /**
     * 에러 여부 확인
     */
    public boolean isError() {
        return !isSuccess();
    }
}

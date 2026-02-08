package com.framework.springbase.global.error.exception;

import com.framework.springbase.global.error.ErrorCode;

/**
 * 인증 관련 예외
 */
public class AuthenticationException extends BusinessException {

    public AuthenticationException(ErrorCode errorCode) {
        super(errorCode);
    }

    public AuthenticationException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}

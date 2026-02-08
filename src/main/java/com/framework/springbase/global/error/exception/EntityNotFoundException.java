package com.framework.springbase.global.error.exception;

import com.framework.springbase.global.error.ErrorCode;

/**
 * 엔티티를 찾지 못했을 때 발생하는 예외
 */
public class EntityNotFoundException extends BusinessException {

    public EntityNotFoundException(String message) {
        super(ErrorCode.RESOURCE_NOT_FOUND, message);
    }

    public EntityNotFoundException(Class<?> entityClass, Object id) {
        super(ErrorCode.RESOURCE_NOT_FOUND, 
              String.format("%s (id: %s)을(를) 찾을 수 없습니다", entityClass.getSimpleName(), id));
    }

    public EntityNotFoundException(Class<?> entityClass, String fieldName, Object fieldValue) {
        super(ErrorCode.RESOURCE_NOT_FOUND, 
              String.format("%s (%s: %s)을(를) 찾을 수 없습니다", entityClass.getSimpleName(), fieldName, fieldValue));
    }
}

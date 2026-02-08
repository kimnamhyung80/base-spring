package com.framework.springbase.global.common.enums;

/**
 * ================================================================
 * 공통 Enum 인터페이스
 * ================================================================
 * 모든 Enum이 구현해야 하는 기본 인터페이스
 * DB 저장 시 code 값 사용, 화면 표시 시 description 사용
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
public interface BaseEnum {
    
    /**
     * DB 저장용 코드 값
     */
    String getCode();
    
    /**
     * 화면 표시용 설명
     */
    String getDescription();
}

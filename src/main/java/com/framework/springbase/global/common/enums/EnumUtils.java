package com.framework.springbase.global.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * ================================================================
 * Enum 유틸리티 & Converter
 * ================================================================
 * Enum <-> DB 변환, JSON 직렬화 지원
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
public class EnumUtils {

    private EnumUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * code로 Enum 찾기
     */
    public static <E extends Enum<E> & BaseEnum> E fromCode(Class<E> enumClass, String code) {
        if (code == null) return null;
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown code [" + code + "] for " + enumClass.getSimpleName()));
    }

    /**
     * code로 Enum 찾기 (없으면 기본값)
     */
    public static <E extends Enum<E> & BaseEnum> E fromCodeOrDefault(
            Class<E> enumClass, String code, E defaultValue) {
        if (code == null) return defaultValue;
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .orElse(defaultValue);
    }

    /**
     * Enum -> code Map 생성
     */
    public static <E extends Enum<E> & BaseEnum> Map<String, E> toCodeMap(Class<E> enumClass) {
        return Arrays.stream(enumClass.getEnumConstants())
                .collect(Collectors.toMap(BaseEnum::getCode, Function.identity()));
    }

    /**
     * Enum -> description Map 생성
     */
    public static <E extends Enum<E> & BaseEnum> Map<String, String> toDescriptionMap(Class<E> enumClass) {
        return Arrays.stream(enumClass.getEnumConstants())
                .collect(Collectors.toMap(BaseEnum::getCode, BaseEnum::getDescription));
    }

    // ========================================================================
    // JPA Converter (예시: UseYn)
    // ========================================================================
    
    @Converter(autoApply = true)
    public static class UseYnConverter implements AttributeConverter<UseYn, String> {
        @Override
        public String convertToDatabaseColumn(UseYn attribute) {
            return attribute != null ? attribute.getCode() : null;
        }

        @Override
        public UseYn convertToEntityAttribute(String dbData) {
            return dbData != null ? UseYn.of(dbData) : null;
        }
    }

    @Converter(autoApply = true)
    public static class DelYnConverter implements AttributeConverter<DelYn, String> {
        @Override
        public String convertToDatabaseColumn(DelYn attribute) {
            return attribute != null ? attribute.getCode() : null;
        }

        @Override
        public DelYn convertToEntityAttribute(String dbData) {
            return dbData != null ? DelYn.of(dbData) : null;
        }
    }

    @Converter(autoApply = true)
    public static class StatusConverter implements AttributeConverter<Status, String> {
        @Override
        public String convertToDatabaseColumn(Status attribute) {
            return attribute != null ? attribute.getCode() : null;
        }

        @Override
        public Status convertToEntityAttribute(String dbData) {
            return dbData != null ? Status.of(dbData) : null;
        }
    }

    // ========================================================================
    // JSON 직렬화 지원 (Jackson)
    // ========================================================================

    /**
     * BaseEnum에 적용할 Jackson Mixin (필요시 사용)
     * 
     * @JsonValue -> getCode() 로 직렬화
     * @JsonCreator -> fromCode() 로 역직렬화
     */
    public interface BaseEnumMixin {
        @JsonValue
        String getCode();

        @JsonCreator
        static <E extends Enum<E> & BaseEnum> E fromCode(Class<E> clazz, String code) {
            return EnumUtils.fromCode(clazz, code);
        }
    }
}

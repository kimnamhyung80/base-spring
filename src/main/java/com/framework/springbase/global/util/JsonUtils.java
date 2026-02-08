package com.framework.springbase.global.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * ================================================================
 * JSON 유틸리티
 * ================================================================
 * JSON 직렬화/역직렬화 관련 공통 유틸리티 메서드
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
public final class JsonUtils {

    private static final ObjectMapper objectMapper;

    static {
        objectMapper = new ObjectMapper();
        // Java 8 날짜/시간 지원
        objectMapper.registerModule(new JavaTimeModule());
        // 날짜를 timestamp가 아닌 문자열로 직렬화
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // 알 수 없는 속성 무시
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // null 필드도 포함
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
    }

    private JsonUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * ObjectMapper 인스턴스 반환
     */
    public static ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    // ==================== Object -> JSON ====================

    /**
     * Object -> JSON 문자열
     */
    public static String toJson(Object object) {
        if (object == null) return null;
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("JSON 직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Object -> Pretty JSON 문자열
     */
    public static String toPrettyJson(Object object) {
        if (object == null) return null;
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("JSON 직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Object -> byte[]
     */
    public static byte[] toBytes(Object object) {
        if (object == null) return new byte[0];
        try {
            return objectMapper.writeValueAsBytes(object);
        } catch (JsonProcessingException e) {
            log.error("JSON byte 변환 실패: {}", e.getMessage());
            return new byte[0];
        }
    }

    // ==================== JSON -> Object ====================

    /**
     * JSON 문자열 -> Object
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        if (json == null || json.isBlank()) return null;
        try {
            return objectMapper.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            log.error("JSON 역직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    /**
     * JSON 문자열 -> Object (TypeReference)
     */
    public static <T> T fromJson(String json, TypeReference<T> typeReference) {
        if (json == null || json.isBlank()) return null;
        try {
            return objectMapper.readValue(json, typeReference);
        } catch (JsonProcessingException e) {
            log.error("JSON 역직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    /**
     * JSON 문자열 -> List
     */
    public static <T> List<T> fromJsonToList(String json, Class<T> clazz) {
        if (json == null || json.isBlank()) return Collections.emptyList();
        try {
            return objectMapper.readValue(json,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (JsonProcessingException e) {
            log.error("JSON 역직렬화 실패: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * JSON 문자열 -> Map
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> fromJsonToMap(String json) {
        if (json == null || json.isBlank()) return Collections.emptyMap();
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (JsonProcessingException e) {
            log.error("JSON 역직렬화 실패: {}", e.getMessage());
            return Collections.emptyMap();
        }
    }

    /**
     * byte[] -> Object
     */
    public static <T> T fromBytes(byte[] bytes, Class<T> clazz) {
        if (bytes == null || bytes.length == 0) return null;
        try {
            return objectMapper.readValue(bytes, clazz);
        } catch (Exception e) {
            log.error("JSON 역직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    // ==================== Object -> Object ====================

    /**
     * Object -> 다른 타입의 Object로 변환
     */
    public static <T> T convert(Object source, Class<T> targetClass) {
        if (source == null) return null;
        return objectMapper.convertValue(source, targetClass);
    }

    /**
     * Object -> Map으로 변환
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> convertToMap(Object source) {
        if (source == null) return Collections.emptyMap();
        return objectMapper.convertValue(source, Map.class);
    }

    /**
     * Map -> Object로 변환
     */
    public static <T> T convertFromMap(Map<String, Object> map, Class<T> clazz) {
        if (map == null || map.isEmpty()) return null;
        return objectMapper.convertValue(map, clazz);
    }

    // ==================== JsonNode ====================

    /**
     * JSON 문자열 -> JsonNode
     */
    public static JsonNode toJsonNode(String json) {
        if (json == null || json.isBlank()) return null;
        try {
            return objectMapper.readTree(json);
        } catch (JsonProcessingException e) {
            log.error("JsonNode 변환 실패: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Object -> JsonNode
     */
    public static JsonNode toJsonNode(Object object) {
        if (object == null) return null;
        return objectMapper.valueToTree(object);
    }

    /**
     * JsonNode -> Object
     */
    public static <T> T fromJsonNode(JsonNode node, Class<T> clazz) {
        if (node == null) return null;
        try {
            return objectMapper.treeToValue(node, clazz);
        } catch (JsonProcessingException e) {
            log.error("JsonNode 역직렬화 실패: {}", e.getMessage());
            return null;
        }
    }

    // ==================== 유효성 검사 ====================

    /**
     * JSON 형식 유효성 검사
     */
    public static boolean isValidJson(String json) {
        if (json == null || json.isBlank()) return false;
        try {
            objectMapper.readTree(json);
            return true;
        } catch (JsonProcessingException e) {
            return false;
        }
    }
}

package com.framework.springbase.global.common.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * ================================================================
 * Redis Service (공통)
 * ================================================================
 * Redis 캐시 및 데이터 저장 공통 서비스
 * 
 * 📌 사용 예시:
 * - 캐시: redisService.set("key", value, 3600);
 * - 조회: redisService.get("key", MyClass.class);
 * - 삭제: redisService.delete("key");
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final RedisTemplate<String, String> stringRedisTemplate;

    // ==================== String 타입 ====================

    /**
     * 값 저장 (TTL 없음)
     */
    public void set(String key, Object value) {
        log.debug("Redis SET - key: {}", key);
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 값 저장 (TTL 지정)
     *
     * @param key     키
     * @param value   값
     * @param seconds TTL (초)
     */
    public void set(String key, Object value, long seconds) {
        log.debug("Redis SET - key: {}, ttl: {}s", key, seconds);
        redisTemplate.opsForValue().set(key, value, seconds, TimeUnit.SECONDS);
    }

    /**
     * 값 저장 (Duration)
     */
    public void set(String key, Object value, Duration duration) {
        log.debug("Redis SET - key: {}, ttl: {}", key, duration);
        redisTemplate.opsForValue().set(key, value, duration);
    }

    /**
     * 값 조회
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 값 조회 (타입 지정)
     */
    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = redisTemplate.opsForValue().get(key);
        if (value != null && type.isInstance(value)) {
            return (T) value;
        }
        return null;
    }

    /**
     * 값 조회 (Optional)
     */
    public <T> Optional<T> getOptional(String key, Class<T> type) {
        return Optional.ofNullable(get(key, type));
    }

    /**
     * 키 존재 여부 확인
     */
    public boolean hasKey(String key) {
        Boolean result = redisTemplate.hasKey(key);
        return result != null && result;
    }

    /**
     * 키 삭제
     */
    public boolean delete(String key) {
        log.debug("Redis DELETE - key: {}", key);
        Boolean result = redisTemplate.delete(key);
        return result != null && result;
    }

    /**
     * 키 패턴으로 삭제
     */
    public long deleteByPattern(String pattern) {
        log.debug("Redis DELETE BY PATTERN - pattern: {}", pattern);
        Set<String> keys = redisTemplate.keys(pattern);
        if (keys != null && !keys.isEmpty()) {
            Long count = redisTemplate.delete(keys);
            return count != null ? count : 0;
        }
        return 0;
    }

    /**
     * TTL 설정
     */
    public boolean expire(String key, long seconds) {
        Boolean result = redisTemplate.expire(key, seconds, TimeUnit.SECONDS);
        return result != null && result;
    }

    /**
     * TTL 조회
     */
    public Long getExpire(String key) {
        return redisTemplate.getExpire(key, TimeUnit.SECONDS);
    }

    // ==================== Hash 타입 ====================

    /**
     * Hash 필드 저장
     */
    public void hSet(String key, String field, Object value) {
        log.debug("Redis HSET - key: {}, field: {}", key, field);
        redisTemplate.opsForHash().put(key, field, value);
    }

    /**
     * Hash 여러 필드 저장
     */
    public void hSetAll(String key, Map<String, Object> map) {
        log.debug("Redis HMSET - key: {}", key);
        redisTemplate.opsForHash().putAll(key, map);
    }

    /**
     * Hash 필드 조회
     */
    public Object hGet(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    /**
     * Hash 전체 조회
     */
    public Map<Object, Object> hGetAll(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     * Hash 필드 삭제
     */
    public Long hDelete(String key, String... fields) {
        return redisTemplate.opsForHash().delete(key, (Object[]) fields);
    }

    /**
     * Hash 필드 존재 여부
     */
    public boolean hHasKey(String key, String field) {
        return redisTemplate.opsForHash().hasKey(key, field);
    }

    // ==================== List 타입 ====================

    /**
     * List 왼쪽에 추가
     */
    public Long lPush(String key, Object value) {
        return redisTemplate.opsForList().leftPush(key, value);
    }

    /**
     * List 오른쪽에 추가
     */
    public Long rPush(String key, Object value) {
        return redisTemplate.opsForList().rightPush(key, value);
    }

    /**
     * List 범위 조회
     */
    public List<Object> lRange(String key, long start, long end) {
        return redisTemplate.opsForList().range(key, start, end);
    }

    /**
     * List 크기 조회
     */
    public Long lSize(String key) {
        return redisTemplate.opsForList().size(key);
    }

    // ==================== Set 타입 ====================

    /**
     * Set에 추가
     */
    public Long sAdd(String key, Object... values) {
        return redisTemplate.opsForSet().add(key, values);
    }

    /**
     * Set 전체 조회
     */
    public Set<Object> sMembers(String key) {
        return redisTemplate.opsForSet().members(key);
    }

    /**
     * Set 멤버 존재 여부
     */
    public boolean sIsMember(String key, Object value) {
        Boolean result = redisTemplate.opsForSet().isMember(key, value);
        return result != null && result;
    }

    /**
     * Set에서 삭제
     */
    public Long sRemove(String key, Object... values) {
        return redisTemplate.opsForSet().remove(key, values);
    }

    // ==================== 증가/감소 ====================

    /**
     * 증가
     */
    public Long increment(String key) {
        return redisTemplate.opsForValue().increment(key);
    }

    /**
     * 지정 값만큼 증가
     */
    public Long increment(String key, long delta) {
        return redisTemplate.opsForValue().increment(key, delta);
    }

    /**
     * 감소
     */
    public Long decrement(String key) {
        return redisTemplate.opsForValue().decrement(key);
    }

    /**
     * 지정 값만큼 감소
     */
    public Long decrement(String key, long delta) {
        return redisTemplate.opsForValue().decrement(key, delta);
    }
}

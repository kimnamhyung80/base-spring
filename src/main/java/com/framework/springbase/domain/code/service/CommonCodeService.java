package com.framework.springbase.domain.code.service;

import com.framework.springbase.domain.code.dto.CommonCodeResponse;
import com.framework.springbase.domain.code.entity.CommonCode;
import com.framework.springbase.domain.code.repository.CommonCodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * ================================================================
 * 공통코드 Service
 * ================================================================
 * 공통코드 조회 및 캐싱 처리
 * 
 * 📌 사용 예시:
 * - 코드 목록: commonCodeService.getCodesByGroup("USER_STATUS")
 * - 코드명 조회: commonCodeService.getCodeName("USER_STATUS", "ACTIVE")
 * - 코드값 조회: commonCodeService.getCodeValue("USER_STATUS", "ACTIVE")
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommonCodeService {

    private final CommonCodeRepository commonCodeRepository;

    private static final String CACHE_NAME = "commonCode";

    /**
     * 그룹별 코드 목록 조회 (캐시)
     *
     * @param groupCode 그룹 코드
     * @return 코드 목록
     */
    @Cacheable(value = CACHE_NAME, key = "'group:' + #groupCode")
    public List<CommonCodeResponse> getCodesByGroup(String groupCode) {
        log.debug("공통코드 조회 - groupCode: {}", groupCode);
        
        List<CommonCode> codes = commonCodeRepository.findByGroupCode(groupCode);
        return codes.stream()
                .map(CommonCodeResponse::from)
                .toList();
    }

    /**
     * 그룹별 코드 목록 조회 (간략 - 셀렉트박스용)
     *
     * @param groupCode 그룹 코드
     * @return 코드 목록 (code, name, value만)
     */
    @Cacheable(value = CACHE_NAME, key = "'simple:' + #groupCode")
    public List<CommonCodeResponse> getSimpleCodesByGroup(String groupCode) {
        log.debug("공통코드 간략 조회 - groupCode: {}", groupCode);
        
        List<CommonCode> codes = commonCodeRepository.findByGroupCode(groupCode);
        return codes.stream()
                .map(CommonCodeResponse::simple)
                .toList();
    }

    /**
     * 특정 코드 조회
     *
     * @param groupCode 그룹 코드
     * @param code      코드
     * @return 코드 정보
     */
    @Cacheable(value = CACHE_NAME, key = "'code:' + #groupCode + ':' + #code")
    public Optional<CommonCodeResponse> getCode(String groupCode, String code) {
        log.debug("공통코드 단건 조회 - groupCode: {}, code: {}", groupCode, code);
        
        return commonCodeRepository.findByGroupCodeAndCode(groupCode, code)
                .map(CommonCodeResponse::from);
    }

    /**
     * 코드명 조회
     *
     * @param groupCode 그룹 코드
     * @param code      코드
     * @return 코드명 (없으면 코드 반환)
     */
    public String getCodeName(String groupCode, String code) {
        return getCode(groupCode, code)
                .map(CommonCodeResponse::getName)
                .orElse(code);
    }

    /**
     * 코드값 조회
     *
     * @param groupCode 그룹 코드
     * @param code      코드
     * @return 코드값 (없으면 null)
     */
    public String getCodeValue(String groupCode, String code) {
        return getCode(groupCode, code)
                .map(CommonCodeResponse::getValue)
                .orElse(null);
    }

    /**
     * 하위 코드 목록 조회
     *
     * @param groupCode  그룹 코드
     * @param parentCode 상위 코드
     * @return 하위 코드 목록
     */
    @Cacheable(value = CACHE_NAME, key = "'parent:' + #groupCode + ':' + #parentCode")
    public List<CommonCodeResponse> getChildCodes(String groupCode, String parentCode) {
        log.debug("하위 코드 조회 - groupCode: {}, parentCode: {}", groupCode, parentCode);
        
        List<CommonCode> codes = commonCodeRepository.findByGroupCodeAndParentCode(groupCode, parentCode);
        return codes.stream()
                .map(CommonCodeResponse::from)
                .toList();
    }

    /**
     * 캐시 초기화 (그룹별)
     *
     * @param groupCode 그룹 코드
     */
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictCache(String groupCode) {
        log.info("공통코드 캐시 초기화 - groupCode: {}", groupCode);
    }

    /**
     * 전체 캐시 초기화
     */
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictAllCache() {
        log.info("공통코드 전체 캐시 초기화");
    }
}

package com.framework.springbase.domain.sample.service;

import com.framework.springbase.domain.sample.dto.*;
import com.framework.springbase.domain.sample.entity.Sample;
import com.framework.springbase.domain.sample.mapper.SampleMapper;
import com.framework.springbase.domain.sample.repository.SampleRepository;
import com.framework.springbase.global.common.dto.PageResponse;
import com.framework.springbase.global.error.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * ================================================================
 * Sample Service
 * ================================================================
 * JPA + MyBatis 혼용 예시
 * - 단순 CRUD: JPA Repository
 * - 복잡한 조회/통계: MyBatis Mapper
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SampleService {

    private final SampleRepository sampleRepository;  // JPA
    private final SampleMapper sampleMapper;          // MyBatis

    // ========================================================================
    // JPA 기반 CRUD
    // ========================================================================

    /**
     * 목록 조회 (JPA - 페이징)
     */
    public PageResponse<SampleResponseDto> getList(SampleSearchDto search, Pageable pageable) {
        log.debug("Sample 목록 조회 - search: {}", search);

        Page<Sample> page = sampleRepository.search(
                search.getKeyword(),
                search.getAuthor(),
                search.getStatus(),
                pageable);

        Page<SampleResponseDto> dtoPage = page.map(SampleResponseDto::from);
        return PageResponse.of(dtoPage);
    }

    /**
     * 상세 조회 (JPA)
     */
    @Cacheable(value = "sample", key = "#id", unless = "#result == null")
    public SampleResponseDto getById(Long id) {
        log.debug("Sample 상세 조회 - id: {}", id);

        Sample sample = sampleRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException(Sample.class, id));

        // 조회수 증가 (별도 트랜잭션으로 처리하는 것이 좋음)
        sampleRepository.increaseViewCount(id);

        return SampleResponseDto.from(sample);
    }

    /**
     * 생성 (JPA)
     */
    @Transactional
    @CacheEvict(value = "sample", allEntries = true)
    public SampleResponseDto create(SampleCreateDto dto) {
        log.info("Sample 생성 - title: {}", dto.getTitle());

        Sample sample = Sample.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .author(dto.getAuthor())
                .build();

        Sample saved = sampleRepository.save(sample);
        return SampleResponseDto.from(saved);
    }

    /**
     * 수정 (JPA)
     */
    @Transactional
    @CacheEvict(value = "sample", key = "#id")
    public SampleResponseDto update(Long id, SampleUpdateDto dto) {
        log.info("Sample 수정 - id: {}", id);

        Sample sample = sampleRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException(Sample.class, id));

        sample.update(dto.getTitle(), dto.getContent());

        return SampleResponseDto.from(sample);
    }

    /**
     * 삭제 (JPA - Soft Delete)
     */
    @Transactional
    @CacheEvict(value = "sample", key = "#id")
    public void delete(Long id) {
        log.info("Sample 삭제 - id: {}", id);

        Sample sample = sampleRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new EntityNotFoundException(Sample.class, id));

        sample.delete();
    }

    // ========================================================================
    // MyBatis 기반 조회 (복잡한 쿼리)
    // ========================================================================

    /**
     * 목록 조회 (MyBatis - 페이징)
     */
    public PageResponse<SampleResponseDto> getListByMybatis(SampleSearchDto search, int page, int size) {
        log.debug("Sample 목록 조회 (MyBatis) - search: {}", search);

        int offset = page * size;
        List<SampleResponseDto> list = sampleMapper.findAll(search, offset, size);
        long total = sampleMapper.countAll(search);

        return PageResponse.of(list, page, size, total);
    }

    /**
     * 상세 조회 (MyBatis)
     */
    public SampleResponseDto getByIdMybatis(Long id) {
        log.debug("Sample 상세 조회 (MyBatis) - id: {}", id);

        SampleResponseDto dto = sampleMapper.findById(id);
        if (dto == null) {
            throw new EntityNotFoundException(Sample.class, id);
        }
        return dto;
    }

    /**
     * 상태별 통계 (MyBatis)
     */
    public List<Map<String, Object>> getStatusStatistics() {
        log.debug("Sample 상태별 통계 조회");
        return sampleMapper.countByStatus();
    }

    /**
     * 조회수 TOP N (MyBatis)
     */
    public List<SampleResponseDto> getTopByViewCount(int limit) {
        log.debug("Sample 조회수 TOP {} 조회", limit);
        return sampleMapper.findTopByViewCount(limit);
    }
}

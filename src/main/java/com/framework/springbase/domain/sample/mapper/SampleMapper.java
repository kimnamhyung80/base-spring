package com.framework.springbase.domain.sample.mapper;

import com.framework.springbase.domain.sample.dto.SampleResponseDto;
import com.framework.springbase.domain.sample.dto.SampleSearchDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * ================================================================
 * Sample MyBatis Mapper
 * ================================================================
 * MyBatis 사용 예시 - 복잡한 쿼리, 동적 SQL
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Mapper
public interface SampleMapper {

    /**
     * 목록 조회 (페이징)
     */
    List<SampleResponseDto> findAll(
            @Param("search") SampleSearchDto search,
            @Param("offset") int offset,
            @Param("limit") int limit);

    /**
     * 전체 개수
     */
    long countAll(@Param("search") SampleSearchDto search);

    /**
     * ID로 조회
     */
    SampleResponseDto findById(@Param("id") Long id);

    /**
     * 상태별 통계
     */
    List<java.util.Map<String, Object>> countByStatus();

    /**
     * 조회수 TOP N
     */
    List<SampleResponseDto> findTopByViewCount(@Param("limit") int limit);
}

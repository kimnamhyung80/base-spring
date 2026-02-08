package com.framework.springbase.domain.code.repository;

import com.framework.springbase.domain.code.entity.CommonCodeGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * ================================================================
 * 공통코드 그룹 Repository
 * ================================================================
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Repository
public interface CommonCodeGroupRepository extends JpaRepository<CommonCodeGroup, Long> {

    /**
     * 그룹 코드로 조회
     */
    Optional<CommonCodeGroup> findByGroupCode(String groupCode);

    /**
     * 활성화된 그룹 코드로 조회
     */
    Optional<CommonCodeGroup> findByGroupCodeAndIsActiveTrue(String groupCode);

    /**
     * 활성화된 그룹 목록 조회
     */
    List<CommonCodeGroup> findByIsActiveTrueOrderBySortOrderAsc();

    /**
     * 중복 체크
     */
    boolean existsByGroupCode(String groupCode);
}

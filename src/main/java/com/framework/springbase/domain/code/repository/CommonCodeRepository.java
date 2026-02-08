package com.framework.springbase.domain.code.repository;

import com.framework.springbase.domain.code.entity.CommonCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * ================================================================
 * 공통코드 Repository
 * ================================================================
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Repository
public interface CommonCodeRepository extends JpaRepository<CommonCode, Long> {

    /**
     * 그룹 코드로 코드 목록 조회
     */
    @Query("SELECT c FROM CommonCode c JOIN FETCH c.group g " +
           "WHERE g.groupCode = :groupCode AND c.isActive = true " +
           "ORDER BY c.sortOrder ASC")
    List<CommonCode> findByGroupCode(@Param("groupCode") String groupCode);

    /**
     * 그룹 코드 + 코드로 단건 조회
     */
    @Query("SELECT c FROM CommonCode c JOIN FETCH c.group g " +
           "WHERE g.groupCode = :groupCode AND c.code = :code AND c.isActive = true")
    Optional<CommonCode> findByGroupCodeAndCode(
            @Param("groupCode") String groupCode,
            @Param("code") String code);

    /**
     * 하위 코드 조회 (계층형 코드용)
     */
    @Query("SELECT c FROM CommonCode c JOIN FETCH c.group g " +
           "WHERE g.groupCode = :groupCode AND c.parentCode = :parentCode AND c.isActive = true " +
           "ORDER BY c.sortOrder ASC")
    List<CommonCode> findByGroupCodeAndParentCode(
            @Param("groupCode") String groupCode,
            @Param("parentCode") String parentCode);

    /**
     * 그룹 ID로 코드 목록 조회
     */
    List<CommonCode> findByGroupIdAndIsActiveTrueOrderBySortOrderAsc(Long groupId);

    /**
     * 중복 체크
     */
    boolean existsByGroupIdAndCode(Long groupId, String code);
}

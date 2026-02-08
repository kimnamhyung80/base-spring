package com.framework.springbase.domain.sample.repository;

import com.framework.springbase.domain.sample.entity.Sample;
import com.framework.springbase.global.common.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * ================================================================
 * Sample JPA Repository
 * ================================================================
 * JPA Repository 예시 - 기본 CRUD + 커스텀 쿼리
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Repository
public interface SampleRepository extends JpaRepository<Sample, Long> {

    // ========================================================================
    // 기본 조회
    // ========================================================================

    /**
     * ID로 조회 (삭제되지 않은 것만)
     */
    Optional<Sample> findByIdAndIsDeletedFalse(Long id);

    /**
     * 상태별 조회
     */
    List<Sample> findByStatusAndIsDeletedFalse(Status status);

    /**
     * 작성자별 조회
     */
    List<Sample> findByAuthorAndIsDeletedFalse(String author);

    // ========================================================================
    // 검색 (페이징)
    // ========================================================================

    /**
     * 전체 목록 (삭제 제외, 페이징)
     */
    Page<Sample> findByIsDeletedFalse(Pageable pageable);

    /**
     * 상태별 목록 (페이징)
     */
    Page<Sample> findByStatusAndIsDeletedFalse(Status status, Pageable pageable);

    /**
     * 키워드 검색 (제목 또는 내용)
     */
    @Query("SELECT s FROM Sample s WHERE s.isDeleted = false " +
           "AND (LOWER(s.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(s.content) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Sample> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    /**
     * 복합 검색
     */
    @Query("SELECT s FROM Sample s WHERE s.isDeleted = false " +
           "AND (:keyword IS NULL OR LOWER(s.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:author IS NULL OR s.author = :author) " +
           "AND (:status IS NULL OR s.status = :status)")
    Page<Sample> search(
            @Param("keyword") String keyword,
            @Param("author") String author,
            @Param("status") Status status,
            Pageable pageable);

    // ========================================================================
    // 집계
    // ========================================================================

    /**
     * 상태별 개수
     */
    long countByStatusAndIsDeletedFalse(Status status);

    /**
     * 작성자별 개수
     */
    long countByAuthorAndIsDeletedFalse(String author);

    // ========================================================================
    // 벌크 업데이트
    // ========================================================================

    /**
     * 조회수 증가
     */
    @Modifying
    @Query("UPDATE Sample s SET s.viewCount = s.viewCount + 1 WHERE s.id = :id")
    int increaseViewCount(@Param("id") Long id);

    /**
     * 상태 일괄 변경
     */
    @Modifying
    @Query("UPDATE Sample s SET s.status = :status WHERE s.id IN :ids")
    int bulkUpdateStatus(@Param("ids") List<Long> ids, @Param("status") Status status);

    /**
     * 소프트 삭제
     */
    @Modifying
    @Query("UPDATE Sample s SET s.isDeleted = true, s.status = 'DELETED' WHERE s.id = :id")
    int softDelete(@Param("id") Long id);
}

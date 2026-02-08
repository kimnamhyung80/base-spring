package com.framework.springbase.domain.user.repository;

import com.framework.springbase.domain.user.entity.AuthProvider;
import com.framework.springbase.domain.user.entity.User;
import com.framework.springbase.domain.user.entity.UserStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 사용자 JPA Repository
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 이메일로 사용자 조회
    Optional<User> findByEmail(String email);

    // 사용자명으로 사용자 조회
    Optional<User> findByUsername(String username);

    // OAuth2 Provider와 Provider ID로 사용자 조회
    Optional<User> findByProviderAndProviderId(AuthProvider provider, String providerId);

    // 이메일 또는 사용자명으로 사용자 조회
    Optional<User> findByEmailOrUsername(String email, String username);

    // 이메일 중복 확인
    boolean existsByEmail(String email);

    // 사용자명 중복 확인
    boolean existsByUsername(String username);

    // 활성 사용자만 이메일로 조회
    @Query("SELECT u FROM User u WHERE u.email = :email AND u.isDeleted = false AND u.status = :status")
    Optional<User> findActiveUserByEmail(@Param("email") String email, @Param("status") UserStatus status);

    // 상태별 사용자 목록 조회
    Page<User> findByStatusAndIsDeletedFalse(UserStatus status, Pageable pageable);
    
    // 상태별 사용자 목록 조회 (페이징)
    Page<User> findByStatus(UserStatus status, Pageable pageable);
    
    // 상태별 사용자 목록 조회 (전체)
    List<User> findByStatus(UserStatus status);

    // 역할로 사용자 목록 조회
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r = :role AND u.isDeleted = false")
    Page<User> findByRole(@Param("role") String role, Pageable pageable);

    // 최근 로그인 사용자 조회
    @Query("SELECT u FROM User u WHERE u.lastLoginAt >= :since AND u.isDeleted = false ORDER BY u.lastLoginAt DESC")
    List<User> findRecentlyLoggedInUsers(@Param("since") LocalDateTime since);

    // 잠긴 계정 조회
    @Query("SELECT u FROM User u WHERE u.lockedUntil IS NOT NULL AND u.lockedUntil > :now")
    List<User> findLockedUsers(@Param("now") LocalDateTime now);

    // 오래된 비활성 계정 조회 (삭제 대상)
    @Query("SELECT u FROM User u WHERE u.lastLoginAt < :cutoffDate AND u.status = 'INACTIVE'")
    List<User> findInactiveUsersBefore(@Param("cutoffDate") LocalDateTime cutoffDate);

    // 벌크 상태 업데이트
    @Modifying
    @Query("UPDATE User u SET u.status = :status WHERE u.id IN :ids")
    int bulkUpdateStatus(@Param("ids") List<Long> ids, @Param("status") UserStatus status);

    // 검색 (이름 또는 이메일)
    @Query("SELECT u FROM User u WHERE u.isDeleted = false AND " +
           "(LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<User> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}

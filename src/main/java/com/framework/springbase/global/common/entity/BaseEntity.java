package com.framework.springbase.global.common.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ================================================================
 * 공통 Base Entity
 * ================================================================
 * 모든 Entity의 부모 클래스
 * 
 * - createdAt: 생성일시 (자동)
 * - updatedAt: 수정일시 (자동)
 * - createdBy: 생성자 (자동)
 * - updatedBy: 수정자 (자동)
 * 
 * [N+1 문제 관련]
 * BaseEntity 상속은 N+1 문제와 무관합니다.
 * N+1은 연관관계(@OneToMany, @ManyToOne 등)의 LAZY 로딩 시 발생.
 * 해결: @BatchSize, @EntityGraph, JOIN FETCH, DTO 직접 조회 사용
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @CreatedBy
    @Column(name = "created_by", length = 100, updatable = false)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by", length = 100)
    private String updatedBy;
}

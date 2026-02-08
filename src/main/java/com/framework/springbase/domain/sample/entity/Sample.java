package com.framework.springbase.domain.sample.entity;

import com.framework.springbase.global.common.entity.BaseEntity;
import com.framework.springbase.global.common.enums.Status;
import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * Sample Entity (JPA 예제)
 * ================================================================
 * JPA 기본 사용법 예시
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Entity
@Table(name = "samples", indexes = {
        @Index(name = "idx_sample_title", columnList = "title"),
        @Index(name = "idx_sample_status", columnList = "status"),
        @Index(name = "idx_sample_created", columnList = "created_at")
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Sample extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sample_id")
    private Long id;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "author", length = 100)
    private String author;

    @Column(name = "view_count")
    @Builder.Default
    private Integer viewCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    @Builder.Default
    private Status status = Status.DRAFT;

    @Column(name = "is_deleted")
    @Builder.Default
    private Boolean isDeleted = false;

    // ========================================================================
    // Business Methods
    // ========================================================================

    public void update(String title, String content) {
        if (title != null) this.title = title;
        if (content != null) this.content = content;
    }

    public void increaseViewCount() {
        this.viewCount++;
    }

    public void publish() {
        this.status = Status.ACTIVE;
    }

    public void archive() {
        this.status = Status.INACTIVE;
    }

    public void delete() {
        this.isDeleted = true;
        this.status = Status.DELETED;
    }
}

package com.framework.springbase.domain.code.entity;

import com.framework.springbase.global.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * 공통코드 엔티티
 * ================================================================
 * 시스템에서 사용하는 코드성 데이터 관리
 * 
 * 📌 사용 예시:
 * - USER_STATUS: ACTIVE(활성), INACTIVE(비활성), PENDING(대기)
 * - ORDER_STATUS: ORDERED(주문), PAID(결제), SHIPPED(배송)
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Entity
@Table(name = "tb_common_code", indexes = {
        @Index(name = "idx_code_group", columnList = "group_id"),
        @Index(name = "idx_code_value", columnList = "group_id, code", unique = true)
})
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class CommonCode extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private CommonCodeGroup group;

    @Column(name = "code", nullable = false, length = 50)
    private String code;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "code_value", length = 500)
    private String value;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "parent_code", length = 50)
    private String parentCode;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "sort_order")
    @Builder.Default
    private Integer sortOrder = 0;

    @Column(name = "extra_value1", length = 500)
    private String extraValue1;

    @Column(name = "extra_value2", length = 500)
    private String extraValue2;

    @Column(name = "extra_value3", length = 500)
    private String extraValue3;
}

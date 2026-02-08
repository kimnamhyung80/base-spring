package com.framework.springbase.domain.code.entity;

import com.framework.springbase.global.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * ================================================================
 * 공통코드 그룹 엔티티
 * ================================================================
 * 공통코드의 그룹(분류) 관리
 * 
 * 📌 사용 예시:
 * - USER_STATUS: 사용자 상태
 * - ORDER_STATUS: 주문 상태
 * - PAYMENT_METHOD: 결제 방법
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Entity
@Table(name = "tb_common_code_group", indexes = {
        @Index(name = "idx_code_group_code", columnList = "group_code", unique = true)
})
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class CommonCodeGroup extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Long id;

    @Column(name = "group_code", nullable = false, unique = true, length = 50)
    private String groupCode;

    @Column(name = "group_name", nullable = false, length = 100)
    private String groupName;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "sort_order")
    @Builder.Default
    private Integer sortOrder = 0;
}

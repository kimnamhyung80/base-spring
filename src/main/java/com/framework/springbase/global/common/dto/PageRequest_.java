package com.framework.springbase.global.common.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * 페이징 요청 DTO
 */
@Getter
@Setter
public class PageRequest_ {

    @Min(value = 0, message = "페이지 번호는 0 이상이어야 합니다")
    private int page = 0;

    @Min(value = 1, message = "페이지 크기는 1 이상이어야 합니다")
    @Max(value = 100, message = "페이지 크기는 100 이하여야 합니다")
    private int size = 20;

    private String sortBy;
    private String sortDirection = "DESC";

    public Pageable toPageable() {
        if (sortBy != null && !sortBy.isEmpty()) {
            Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection)
                    .orElse(Sort.Direction.DESC);
            return PageRequest.of(page, size, Sort.by(direction, sortBy));
        }
        return PageRequest.of(page, size);
    }

    public Pageable toPageable(String defaultSortBy) {
        Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection)
                .orElse(Sort.Direction.DESC);
        String sort = (sortBy != null && !sortBy.isEmpty()) ? sortBy : defaultSortBy;
        return PageRequest.of(page, size, Sort.by(direction, sort));
    }

    public int getOffset() {
        return page * size;
    }
}

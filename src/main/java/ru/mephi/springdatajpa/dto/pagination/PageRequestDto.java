package ru.mephi.springdatajpa.dto.pagination;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PageRequestDto {
    private Integer page = 0;
    private Integer size = 10;
    private String sortBy;
    private String direction = "ASC";

    public Pageable toPageable() {
        if (sortBy != null && !sortBy.isEmpty()) {
            Sort.Direction sortDirection = Sort.Direction.fromString(direction);
            return PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        }
        return PageRequest.of(page, size);
    }
}

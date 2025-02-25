package com.habsida.moragoproject.models.dtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
public class PageResponseDto<T> {
    private List<T> content;
    private int page = 0;
    private int size = 10;
    private long totalElements;
    private int totalPages;

    public PageResponseDto(Page<T> pageData) {
        this.content = pageData.getContent();
        this.page = pageData.getNumber();
        this.size = pageData.getSize();
        this.totalElements = pageData.getTotalElements();
        this.totalPages = pageData.getTotalPages();
    }
    public PageResponseDto(int page, int size) {
        this.page = page;
        this.size = size;
    }
}

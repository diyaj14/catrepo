package com.employee.giraffe.dto;

public record PaginationMetadata(
        int currentPage,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean isFirst,
        boolean isLast
) {}


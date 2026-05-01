package com.ashish.elasticsearch_business.dto;

public record Pagination(int page,
                         int size,
                         int totalElements,
                         int totalPages) {
}

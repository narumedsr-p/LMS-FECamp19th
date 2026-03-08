package com.fecamp19.backend.dtos.interactions.utils;

public record  MetaDTO(
        Integer totalItems,
        Integer limit,
        Integer totalPages,
        Integer currentPage
){}

package com.fecamp19.backend.dtos.interactions.utils;

public record BoardUpdateTimeResponseDTO (
    Long boardId,
    String updatedAt
) {}

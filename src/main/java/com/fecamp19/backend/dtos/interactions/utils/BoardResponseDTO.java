package com.fecamp19.backend.dtos.interactions.utils;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record BoardResponseDTO (
        Long boardId,
        String subject,
        String topic,
        String description,
        boolean resolved,
        Long creator_id,
        String createdAt,
        String  updatedAt
) {}

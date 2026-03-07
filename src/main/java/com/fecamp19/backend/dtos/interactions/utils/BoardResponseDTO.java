package com.fecamp19.backend.dtos.interactions.utils;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record BoardResponseDTO (
        long boardId,
        String subject,
        String description,
        boolean resolved,
        long creator_id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

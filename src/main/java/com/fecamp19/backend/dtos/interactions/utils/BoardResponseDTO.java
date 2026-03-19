package com.fecamp19.backend.dtos.interactions.utils;

public record BoardResponseDTO (
        Long boardId,
        String subject,
        String topic,
        String description,
        boolean resolved,
        // Long creator_id,
        boolean isOwner, // required by frontend
        String createdAt,
        String  updatedAt
) {}

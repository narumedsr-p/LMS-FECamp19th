package com.fecamp19.backend.dtos.interactions.utils;

import java.time.LocalDateTime;
import java.util.List;

public record ConversationResponseDTO(
        long conversationId,
        String message,
        List<AuthorDTO> author,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public record AuthorDTO(
           String displayName,
           String role
    ) {}
}

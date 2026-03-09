package com.fecamp19.backend.dtos.interactions.utils;

import java.time.LocalDateTime;
import java.util.List;

public record ConversationResponseDTO(
        Long conversationId,
        String message,
        AuthorDTO author,
        String createdAt,
        String updatedAt
) {
    public record AuthorDTO(
           String displayName,
           String role
    ) {}
}

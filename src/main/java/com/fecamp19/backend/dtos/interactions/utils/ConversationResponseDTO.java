package com.fecamp19.backend.dtos.interactions.utils;

import java.util.List;

public record ConversationResponseDTO(
        Long conversationId,
        String message,
        AuthorDTO author,
        boolean isOwner,
        String createdAt,
        String updatedAt,
        List<String> materialUrls
) {
    public record AuthorDTO(
           String displayName,
           String role
    ) {}
}

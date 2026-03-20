package com.fecamp19.backend.dtos.interactions.utils;

public record ConversationResponseDTO(
        Long conversationId,
        String message,
        AuthorDTO author,
        boolean isOwner,
        String createdAt,
        String updatedAt
) {
    public record AuthorDTO(
           String displayName,
           String role
    ) {}
}

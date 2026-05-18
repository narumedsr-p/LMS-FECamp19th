package com.fecamp19.backend.dtos.interactions.utils;

import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.enums.ROLE;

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
           List<ROLE> roles,
           PROFILETYPE profileType
    ) {}
}

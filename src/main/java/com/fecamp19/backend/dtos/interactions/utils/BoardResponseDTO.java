package com.fecamp19.backend.dtos.interactions.utils;

public record BoardResponseDTO (
        Long boardId,
        String subject,
        String topic,
        String description,
        String firstname, // required by frontend
        String lastname, // required by frontend
        ConversationResponseDTO firstMessage,
        ConversationResponseDTO lastestMessage,
        boolean resolved,
        // Long creator_id,
        boolean isOwner, // required by frontend
        String createdAt,
        String  updatedAt
) {}

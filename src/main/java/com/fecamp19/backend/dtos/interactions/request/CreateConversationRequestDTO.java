package com.fecamp19.backend.dtos.interactions.request;

public record CreateConversationRequestDTO(
        // @NotBlank(message = "Message is required and cannot be blank")
        String message,
        boolean emptyUrl
) {}

package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;

public record CreateConversationRequestDTO(
        @NotBlank(message = "Message is required and cannot be blank")
        String message
) {}

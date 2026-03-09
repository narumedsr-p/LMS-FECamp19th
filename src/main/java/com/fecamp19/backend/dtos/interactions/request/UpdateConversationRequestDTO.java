package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.Pattern;

public record UpdateConversationRequestDTO(
        @Pattern(regexp = ".*\\S.*", message = "Message cannot be blank")
        String message
) {}

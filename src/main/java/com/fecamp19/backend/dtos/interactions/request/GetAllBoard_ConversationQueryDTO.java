package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record GetAllBoard_ConversationQueryDTO(
        // @NotNull(message = "Page is required")
        @Positive(message = "Page must be a positive number")
        Integer page,

        // @NotNull(message = "Limit is required")
        @Min(value = 1, message = "Page must be at least 1")
        @Max(value = 100, message = "Page cannot exceed 100")
        Integer limit,

        String subject,

        Boolean onlyMe,
        Boolean resolved
){}

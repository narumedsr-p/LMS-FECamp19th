package com.fecamp19.backend.dtos.interactions.request;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateBoardRequestDTO(
        @NotNull(message = "Subject is required")
        SUBJECT subject,

        @NotBlank(message = "Topic is required")
        String topic,

        @NotBlank(message = "Description is required")
        String description
) {}

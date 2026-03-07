package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UpdateBoardRequestDTO(
        @Pattern(regexp = ".*\\S.*", message = "Topic cannot be blank")
        String topic,
        @Pattern(regexp = ".*\\S.*", message = "Description cannot be blank")
        String description,
        boolean resolved
) {}

package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateFeedbackRequestDTO (
    String title,
    @NotBlank(message = "Description cannot be blank")
    String description
) {}

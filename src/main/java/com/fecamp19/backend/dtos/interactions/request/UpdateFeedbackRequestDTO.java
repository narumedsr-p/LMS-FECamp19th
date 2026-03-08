package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateFeedbackRequestDTO (
    @NotBlank(message = "Description cannot be blank")
    String description
) {}

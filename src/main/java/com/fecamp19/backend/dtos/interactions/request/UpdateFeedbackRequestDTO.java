package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record UpdateFeedbackRequestDTO (
    @Positive(message = "Feedback ID must be a positive number")
    Long feedbackId,
    @NotBlank(message = "Description cannot be blank")
    String description
) {}

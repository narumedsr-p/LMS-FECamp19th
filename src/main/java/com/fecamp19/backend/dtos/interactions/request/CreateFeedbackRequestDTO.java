package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateFeedbackRequestDTO (
    @NotBlank(message = "Title cannot be blank")
    String title,
    @NotBlank(message = "Description cannot be blank")
    String description,
    @Positive(message = "Class ID must be a positive number")
    Long classId
) {}

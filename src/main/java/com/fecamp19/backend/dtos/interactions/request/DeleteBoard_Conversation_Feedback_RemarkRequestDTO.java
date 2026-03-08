package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.Positive;

public record DeleteFeedback_RemarkRequestDTO (
    @Positive(message = "ID for deletion must be a positive number")
    Long id
) {}

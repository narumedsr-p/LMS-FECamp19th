package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateRemarkRequestDTO (
    @Positive(message = "Camper ID must be a positive number")
    Long camperId,
    @NotBlank(message = "Note cannot be blank")
    String note
) {}

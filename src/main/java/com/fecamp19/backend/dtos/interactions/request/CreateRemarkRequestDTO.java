package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.NotBlank;

public record CreateRemarkRequestDTO (
    @NotBlank(message = "Note cannot be blank")
    String note
) {}

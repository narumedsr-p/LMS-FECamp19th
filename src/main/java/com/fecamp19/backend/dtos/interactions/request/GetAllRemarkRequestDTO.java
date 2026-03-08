package com.fecamp19.backend.dtos.interactions.request;

import jakarta.validation.constraints.Positive;

public record GetAllRemarkRequestDTO (
    @Positive(message = "Camper ID must be a positive number")
    Long camperId,
    String sortByOrder
) {}

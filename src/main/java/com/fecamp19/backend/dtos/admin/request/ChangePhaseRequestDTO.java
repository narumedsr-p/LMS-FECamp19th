package com.fecamp19.backend.dtos.admin.request;

import jakarta.validation.constraints.NotNull;

public record ChangePhaseRequestDTO(
        @NotNull(message = "new_phase is required")
        String new_phase,
        @NotNull(message = "password is required")
        String password
) {
}

package com.fecamp19.backend.dtos.admin.request;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordUserRequestDTO(
        @NotBlank(message = "new_password not blank is required")
        String new_password
) {
}

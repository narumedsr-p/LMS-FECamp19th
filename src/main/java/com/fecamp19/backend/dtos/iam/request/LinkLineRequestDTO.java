package com.fecamp19.backend.dtos.iam.request;

import jakarta.validation.constraints.NotNull;

public record LinkLineRequestDTO (
        @NotNull(message = "lineUserId is required")
        String lineUserId,
        @NotNull(message = "lineDisplayName is required")
        String lineDisplayName,
        @NotNull(message = "username is required")
        String username,
        @NotNull(message = "password is required")
        String password
){
}

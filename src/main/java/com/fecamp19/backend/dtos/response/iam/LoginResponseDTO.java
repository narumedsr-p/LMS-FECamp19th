package com.fecamp19.backend.dtos.response.iam;

public record LoginResponseDTO(
        String status,
        String message,
        UserDataLoginDTO data,
        String timestamp
) {
}

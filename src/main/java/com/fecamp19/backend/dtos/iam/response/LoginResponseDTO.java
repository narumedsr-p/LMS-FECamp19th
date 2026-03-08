package com.fecamp19.backend.dtos.iam.response;

public record LoginResponseDTO(
        String status,
        String message,
        UserDataLoginDTO data,
        String timestamp
) {
}

package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PresignedUrlRequestDTO(
        @NotBlank String fileName,
        @NotBlank String contentType,
        @Positive long fileSize
) {}

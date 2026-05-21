package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record ConfirmMaterialUploadRequestDTO(
        @NotBlank String fileKey,
        @NotBlank String fileUrl,
        @NotBlank String fileName,
        @NotBlank String fileType,
        @Positive int fileSize,
        @NotBlank String title,
        String description,
        @NotEmpty List<Long> baanIds
) {}

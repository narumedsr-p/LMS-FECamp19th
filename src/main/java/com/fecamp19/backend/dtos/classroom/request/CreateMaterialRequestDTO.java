package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public record CreateMaterialRequestDTO(
    @NotBlank
    String fileName,

    @NotBlank
    String title,
    String description,

    @NotEmpty
    List<Long> baanIds
) {}

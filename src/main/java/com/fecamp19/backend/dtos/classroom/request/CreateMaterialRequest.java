package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public record CreateMaterialRequest (
    @NotBlank
    String fileName,

    @NotBlank
    String title,
    String description,

    @NotNull
    MultipartFile file,

    @NotEmpty
    List<Long> baanIds
) {}

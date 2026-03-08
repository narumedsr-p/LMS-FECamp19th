package com.fecamp19.backend.dtos.request.classroom;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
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
    List<String> baanIds
) {}

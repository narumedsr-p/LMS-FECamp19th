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

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMaterialRequest {
    @NotBlank
    private String fileName;

    @NotBlank
    private String title;
    private String description;

    @NotNull
    private MultipartFile file;

    @NotEmpty
    private List<String> baanIds;
}

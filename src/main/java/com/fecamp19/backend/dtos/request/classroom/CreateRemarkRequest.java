package com.fecamp19.backend.dtos.request.classroom;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public record CreateRemarkRequest (
    @NotBlank
    String note
) {}

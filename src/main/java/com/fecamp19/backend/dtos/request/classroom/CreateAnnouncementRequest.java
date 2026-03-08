package com.fecamp19.backend.dtos.request.classroom;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public record CreateAnnouncementRequest (
    @NotBlank
    String title,
    String description,

    @NotEmpty
    List<String> baanIds
) {}

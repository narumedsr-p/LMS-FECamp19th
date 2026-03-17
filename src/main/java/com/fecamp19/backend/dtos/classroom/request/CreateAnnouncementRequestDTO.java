package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateAnnouncementRequestDTO(
    @NotBlank
    String topic,
    String message,

    @NotEmpty
    List<Long> baanIds
) {}

package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotNull;

public record CreateTeacherRequestDTO(
    @NotNull
    Long staffId
) {}

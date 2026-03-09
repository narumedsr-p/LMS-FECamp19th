package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotBlank;

public record CreateTeacherRequest (
    @NotBlank
    Long staffId
) {}

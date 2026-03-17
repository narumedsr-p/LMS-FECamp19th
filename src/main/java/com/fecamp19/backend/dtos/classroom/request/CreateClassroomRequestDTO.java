package com.fecamp19.backend.dtos.classroom.request;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.validation.constraints.NotNull;

public record CreateClassroomRequestDTO(
    @NotNull
    SUBJECT subject
) {}

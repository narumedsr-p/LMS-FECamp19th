package com.fecamp19.backend.dtos.classroom.request;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.validation.constraints.NotNull;

public record CreateClassroomRequest (
    @NotNull
    SUBJECT subject
) {}

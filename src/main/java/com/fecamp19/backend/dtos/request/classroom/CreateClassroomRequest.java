package com.fecamp19.backend.dtos.request.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public record CreateClassroomRequest (
    @NotNull
    SUBJECT subject
) {}

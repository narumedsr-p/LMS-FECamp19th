package com.fecamp19.backend.dtos.request.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateClassroomRequest {
    @NotNull
    private SUBJECT subject;
}

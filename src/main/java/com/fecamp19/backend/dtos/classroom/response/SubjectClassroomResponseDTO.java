package com.fecamp19.backend.dtos.classroom.response;

import com.fecamp19.backend.enums.SUBJECT;

import java.util.List;

public record SubjectClassroomResponseDTO(
        SUBJECT subject,
        List<Classroom> classrooms
) {
    public record Classroom(
            Long classId,
            Long baanId,
            String baanTitle
    ) {}
}

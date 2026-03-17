package com.fecamp19.backend.dtos.classroom.response;

import com.fecamp19.backend.enums.SUBJECT;

import java.util.List;

public record ClassroomResponseDTO(
    Long classId,
    Long baanId,
    SUBJECT subject,
    List<TeacherResponseDTO> staffs
) {}

package com.fecamp19.backend.dtos.classroom.response;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;

public record TeacherResponseDTO(
    String name,
    ENGINEERDEPARTMENT engineerDepartment
) {}

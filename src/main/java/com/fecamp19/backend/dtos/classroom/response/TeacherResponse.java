package com.fecamp19.backend.dtos.classroom.response;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;

public record TeacherResponse (
    String name,
    ENGINEERDEPARTMENT engineerDepartment
) {}

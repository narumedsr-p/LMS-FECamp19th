package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public record TeacherResponse (
    String name,
    ENGINEERDEPARTMENT engineerDepartment
) {}

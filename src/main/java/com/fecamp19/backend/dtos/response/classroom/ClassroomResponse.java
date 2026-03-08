package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public record ClassroomResponse (
    String classId,
    String baanId,
    SUBJECT subject,
    List<TeacherResponse> staffs
) {}

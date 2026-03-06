package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassroomResponse {
    private String classId;
    private String baanId;
    private SUBJECT subject;
    private List<TeacherResponse> staffs;
}

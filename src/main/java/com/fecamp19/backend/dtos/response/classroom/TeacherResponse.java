package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherResponse {
    private String name;
    private ENGINEERDEPARTMENT engineerDepartment;
}

package com.fecamp19.backend.dtos.response.classroom;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BaanResponse {
    private String baanId;
    private String title;
    private String description;
    private String scheduleUrl;
}

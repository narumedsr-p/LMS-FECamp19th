package com.fecamp19.backend.dtos.response.classroom;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public record BaanResponse (
    String baanId,
    String title,
    String description,
    String scheduleUrl
) {}

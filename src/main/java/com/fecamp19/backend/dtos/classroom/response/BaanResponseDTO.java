package com.fecamp19.backend.dtos.classroom.response;

public record BaanResponseDTO(
    Long baanId,
    String title,
    String description,
    String scheduleUrl
) {}

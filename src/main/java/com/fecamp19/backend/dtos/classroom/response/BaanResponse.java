package com.fecamp19.backend.dtos.classroom.response;

public record BaanResponse (
    Long baanId,
    String title,
    String description,
    String scheduleUrl
) {}

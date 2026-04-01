package com.fecamp19.backend.dtos.examination.response;

public record StatisticsVckDTO(
        float mean,
        float median,
        float max,
        float min,
        float sd,
        String scoreRange
) {}

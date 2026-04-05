package com.fecamp19.backend.dtos.examination.response;

public record StatisticsCamperDTO(
        float mean,
        float median,
        float max,
        float min,
        float sd,
        Integer percentile,
        String scoreRange
) {}

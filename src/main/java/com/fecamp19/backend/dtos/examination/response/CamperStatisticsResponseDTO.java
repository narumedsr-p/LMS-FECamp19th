package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record CamperStatisticsResponseDTO(
    TESTTYPE testType,
    SUBJECT subject,
    Statistics statistics
){
    public record Statistics(
            Double mean,
            Double median,
            Double max,
            Double min,
            Double sd,
            Double percentile,
            String scoreRange // "0-100"
    ) {}
}
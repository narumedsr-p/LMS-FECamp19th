package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record StatisticsResponseDTO(
    TESTTYPE testType,
    SUBJECT subject,
    double fullScore,
    Statistics statistics
){
    public record Statistics(
            double mean,
            double median,
            double sd
    ) {}
}

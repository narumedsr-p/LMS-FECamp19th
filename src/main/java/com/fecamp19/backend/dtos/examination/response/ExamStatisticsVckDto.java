package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record ExamStatisticsVckDto(
        TESTTYPE testType,
        SUBJECT subject,
        StatisticsVckDto statistics
) {}

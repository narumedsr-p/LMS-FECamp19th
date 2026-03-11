package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record ExamStatisticsCamperDto(
        TESTTYPE testType,
        SUBJECT subject,
        StatisticsCamperDto statistics
) {}
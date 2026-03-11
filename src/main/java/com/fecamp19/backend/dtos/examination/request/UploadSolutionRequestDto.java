package com.fecamp19.backend.dtos.examination.request;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record UploadSolutionRequestDto(
        TESTTYPE testType,
        SUBJECT subject,
        QType qType,
        Integer questionNumber,
        String exam,
        String solution
) {}

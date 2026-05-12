package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

import java.util.List;

public record CamperAnswerListResponseDTO(
        TESTTYPE testType,
        SUBJECT subject,
        List<CamperAnswerResponseDTO> questions
) {}
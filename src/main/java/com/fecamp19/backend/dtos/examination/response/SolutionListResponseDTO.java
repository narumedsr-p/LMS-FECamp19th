package com.fecamp19.backend.dtos.examination.response;

import java.util.List;

import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.enums.SUBJECT;

public record SolutionListResponseDTO(
        TESTTYPE testType,
        SUBJECT subject,
        List<SolutionResponseDTO> solutions
) {}
package com.fecamp19.backend.dtos.examination.response;

import java.util.List;

import com.fecamp19.backend.enums.TESTTYPE;

public record ScoreListResponseDTO(
        TESTTYPE testType,
        List<ScoreResponseDTO> scores
) {}

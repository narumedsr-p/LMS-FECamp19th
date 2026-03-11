package com.fecamp19.backend.dtos.examination.response;

import java.util.List;

import com.fecamp19.backend.enums.TESTTYPE;

public record ScoreListResponseCamperDto(
        TESTTYPE testType,
        List<ScoreResponseDto> scores
) {}

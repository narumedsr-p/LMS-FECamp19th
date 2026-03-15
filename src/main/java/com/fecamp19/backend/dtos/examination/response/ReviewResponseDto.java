package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.QType;

public record ReviewResponseDto(
     Integer questionNumber,
     QType qtype,
     boolean correct,
     String solution
){}
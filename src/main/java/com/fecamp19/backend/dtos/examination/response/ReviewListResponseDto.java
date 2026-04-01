package com.fecamp19.backend.dtos.examination.response;

import java.util.List;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

public record ReviewListResponseDTO (
     TESTTYPE testType,
     SUBJECT subject,
     List<ReviewResponseDTO> questions
) {}



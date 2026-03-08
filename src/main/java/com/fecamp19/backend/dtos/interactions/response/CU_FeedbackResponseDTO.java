package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.FeedbackResponseDTO;

public record CU_FeedbackResponseDTO (
    String status,
    FeedbackResponseDTO data
) {}

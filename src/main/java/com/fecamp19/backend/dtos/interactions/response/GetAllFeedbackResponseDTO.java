package com.fecamp19.backend.dtos.interactions.response;

import java.util.List;

import com.fecamp19.backend.dtos.interactions.utils.FeedbackResponseDTO;

public record GetAllFeedbackResponseDTO (
    String status,
    List<FeedbackResponseDTO> data
) {}

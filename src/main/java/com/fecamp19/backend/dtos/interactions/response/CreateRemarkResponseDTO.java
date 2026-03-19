package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.RemarkResponseDTO;

public record CreateRemarkResponseDTO (
    String status,
    RemarkResponseDTO data
) {}

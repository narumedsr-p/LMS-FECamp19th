package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.CountRemarkResponseDTO;

public record GetCountRemarkResponseDTO (
    String status,
    CountRemarkResponseDTO data
) {}

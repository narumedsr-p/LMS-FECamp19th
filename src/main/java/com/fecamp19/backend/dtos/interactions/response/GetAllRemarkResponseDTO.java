package com.fecamp19.backend.dtos.interactions.response;

import java.util.List;

import com.fecamp19.backend.dtos.interactions.utils.RemarkResponseDTO;

public record GetAllRemarkResponseDTO (
    String status,
    List<RemarkResponseDTO> data
) {}

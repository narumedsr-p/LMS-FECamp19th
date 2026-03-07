package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;

import java.util.List;

public record CRU_BoardResponseDTO(
        String status,
        List<BoardResponseDTO> data
) {}

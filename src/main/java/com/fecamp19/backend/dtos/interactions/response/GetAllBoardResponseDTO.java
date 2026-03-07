package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.MetaDTO;

import java.util.List;

public record GetAllBoardResponseDTO(
    String status,
    List<BoardResponseDTO> data,
    MetaDTO meta
) {}

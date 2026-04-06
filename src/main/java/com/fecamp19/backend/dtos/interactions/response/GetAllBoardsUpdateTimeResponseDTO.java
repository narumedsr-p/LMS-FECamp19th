package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.BoardUpdateTimeResponseDTO;

import java.util.List;

public record GetAllBoardsUpdateTimeResponseDTO (
    String status,
    List<BoardUpdateTimeResponseDTO> data
) {}

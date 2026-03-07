package com.fecamp19.backend.services.interactions;

import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_InteractionQueryDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class BoardService {
    public GetAllBoardResponseDTO getAllBoardByQuery(GetAllBoard_InteractionQueryDTO dto) {
        return null;
    }

    public CRU_BoardResponseDTO getSpecificBoard(Integer boardId) {
        return null;
    }
}

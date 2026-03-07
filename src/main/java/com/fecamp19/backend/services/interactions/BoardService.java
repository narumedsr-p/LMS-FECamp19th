package com.fecamp19.backend.services.interactions;

import com.fecamp19.backend.dtos.interactions.request.CreateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.repositories.interaction.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepository;

    private BoardResponseDTO convertBoardToDTO(Board board) {
        return new BoardResponseDTO(
                board.getId(),
                board.getSubject().toString(),
                board.getTopic(),
                board.getDescription(),
                board.getResolved(),
                board.getCreator().getId(),
                board.getCreatedAt().toString(),
                board.getUpdatedAt().toString()
        );
    }

    public GetAllBoardResponseDTO getAllBoardByQuery(GetAllBoard_ConversationQueryDTO dto) {
        return null;
    }

    public CRU_BoardResponseDTO getSpecificBoard(Long boardId) {
        return boardRepository.findById(boardId)
                .map(this::convertBoardToDTO)
                .map(dto -> new CRU_BoardResponseDTO("success", dto))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
    }

    public CRU_BoardResponseDTO createBoard(CreateBoardRequestDTO dto) {
        return null;
    }

    public CRU_BoardResponseDTO updateBoard(Long boardId, UpdateBoardRequestDTO dto) {
        return null;
    }

    public void deleteBoard(Long boardId) {
    }
}

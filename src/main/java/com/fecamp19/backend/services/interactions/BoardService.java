package com.fecamp19.backend.services.interactions;

import com.fecamp19.backend.dtos.interactions.request.CreateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepository;
    @Autowired
    private UserRepository userRepository;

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

    public CRU_BoardResponseDTO createBoard(Long user_id, CreateBoardRequestDTO dto) {
        User author = userRepository.findById(user_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Board board = boardRepository.save(Board.builder()
                .subject(dto.subject())
                .topic(dto.topic())
                .description(dto.description())
                .creator(author)
                .resolved(false)
                .build());
        return new CRU_BoardResponseDTO("success",convertBoardToDTO(board));
    }

    public CRU_BoardResponseDTO updateBoard(Long boardId, Long userId, UpdateBoardRequestDTO dto) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        if (!board.getCreator().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Board isn't owned by this user");
        }
        board.setTopic(dto.topic() != null ? dto.topic() : board.getTopic());
        board.setDescription(dto.description() != null ? dto.description() : board.getDescription());
        board.setResolved(dto.resolved() != null ? dto.resolved() : board.getResolved());
        boardRepository.save(board);
        return new CRU_BoardResponseDTO("success", convertBoardToDTO(board));
    }

    public void deleteBoard(Long boardId, Long userId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        if (!board.getCreator().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Board isn't owned by this user");
        }
        boardRepository.delete(board);
    }
}

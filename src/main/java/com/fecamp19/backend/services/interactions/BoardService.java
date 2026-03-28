package com.fecamp19.backend.services.interactions;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.interactions.request.CreateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.MetaDTO;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.BoardRepository;

import jakarta.transaction.Transactional;

@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepository;
    @Autowired
    private UserRepository userRepository;

    private BoardResponseDTO convertBoardToDTO(Board board, Long userId) {
        return new BoardResponseDTO(
                board.getId(),
                board.getSubject().toString(),
                board.getTopic(),
                board.getDescription(),
                board.getCreator() != null ? (board.getCreator().getCamper() != null ? board.getCreator().getCamper().getName() : (board.getCreator().getStaff() != null ? board.getCreator().getStaff().getName() : null)) : null,
                board.getCreator() != null ? (board.getCreator().getCamper() != null ? board.getCreator().getCamper().getSurname() : (board.getCreator().getStaff() != null ? board.getCreator().getStaff().getSurname() : null)) : null,
                board.getResolved(),
                // board.getCreator() != null ? board.getCreator().getId() : null,
                board.getCreator() != null ? board.getCreator().getId().equals(userId) : false, // required by frontend
                board.getCreatedAt().toString(),
                board.getUpdatedAt().toString()
        );
    }

    private Page<Board> getAllBoards(int page, int size) {
        Pageable pageable = PageRequest.of(page,size, Sort.Direction.DESC, "createdAt");
        return  boardRepository.findAll(pageable);
    }

    private Page<Board> getAllBoardsOnlyMe(int page, int size, Long userId) {
        Pageable pageable = PageRequest.of(page,size, Sort.Direction.DESC, "createdAt");
        return  boardRepository.findByCreatorId(userId,pageable);
    }

    private Page<Board> getAllResolvedBoard(int page, int size, boolean resolved) {
        Pageable pageable = PageRequest.of(page,size, Sort.Direction.DESC, "createdAt");
        return  boardRepository.findByResolved(resolved, pageable);
    }

    private Page<Board> getAllResolvedBoardBoardsOnlyMe(int page, int size, Long userId, boolean resolved) {
        Pageable pageable = PageRequest.of(page,size, Sort.Direction.DESC, "createdAt");
        return  boardRepository.findByCreatorIdAndResolved(userId, resolved, pageable);
    }

    @Transactional
    public GetAllBoardResponseDTO getAllBoardByQuery(Long userId,GetAllBoard_ConversationQueryDTO dto) {
        try {
            Page<Board> boardPage;
            if (dto.onlyMe() == null || !dto.onlyMe()) {
                if(dto.resolved() == null) {
                    boardPage = getAllBoards(dto.page() - 1, dto.limit());
                } else {
                    boardPage = getAllResolvedBoard(dto.page() - 1, dto.limit(), dto.resolved());
                }
            } else {
                if(dto.resolved() == null) {
                    boardPage = getAllBoardsOnlyMe(dto.page()-1,dto.limit(),userId);
                } else {
                    boardPage = getAllResolvedBoardBoardsOnlyMe(dto.page() - 1, dto.limit(), userId, dto.resolved());
                }
            }
            List<BoardResponseDTO> data = boardPage.getContent().stream()
                    .map(board -> convertBoardToDTO(board, userId))
                    // .filter(board -> (dto.resolved() != null? board.resolved() == dto.resolved() : true)) // required by frontend
                    .toList();
            MetaDTO meta = new MetaDTO(
                    (int) boardPage.getTotalElements(), // totalItems
                    boardPage.getSize(),                // limit (k)
                    boardPage.getTotalPages(),          // totalPages
                    boardPage.getNumber() + 1           // currentPage
            );
            return new GetAllBoardResponseDTO("success", data, meta);
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching boards : " + e.getMessage()
            );
        }
    }

    public CRU_BoardResponseDTO getSpecificBoard(Long userId, Long boardId) {
        return boardRepository.findById(boardId)
                .map(board -> convertBoardToDTO(board, userId))
                .map(dto -> new CRU_BoardResponseDTO("success", dto))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
    }

    public CRU_BoardResponseDTO createBoard(Long userId, CreateBoardRequestDTO dto) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Board board = boardRepository.save(Board.builder()
                .subject(dto.subject())
                .topic(dto.topic())
                .description(dto.description())
                .creator(author)
                .resolved(false)
                .build());
        return new CRU_BoardResponseDTO("success",convertBoardToDTO(board, userId));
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
        Board updatedBoard = boardRepository.save(board);
        return new CRU_BoardResponseDTO("success", convertBoardToDTO(updatedBoard, userId));
    }

    public void deleteBoard(Long boardId, Long userId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        if (!board.getCreator().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Board isn't owned by this user");
        } else {
            boardRepository.delete(board);
        }
    }
}

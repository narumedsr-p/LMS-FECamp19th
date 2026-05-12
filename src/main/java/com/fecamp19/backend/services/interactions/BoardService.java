package com.fecamp19.backend.services.interactions;

import java.util.List;

import org.hibernate.boot.model.internal.Nullability;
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
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardsUpdateTimeResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.BoardUpdateTimeResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.MetaDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.models.interaction.Conversation;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.BoardRepository;
import com.fecamp19.backend.repositories.interaction.ConversationRepository;
import com.fecamp19.backend.services.webapi.ApiService;

import jakarta.transaction.Transactional;

@Service
public class BoardService {
    @Autowired
    private BoardRepository boardRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ConversationRepository conversationRepository;
    @Autowired
    private ApiService apiService;

    private BoardResponseDTO convertBoardToDTO(Board board, Long userId) {
        Conversation first = null;
        Conversation latest = null;
        // List<Conversation> l = conversationRepository.findByBoardId(board.getId());
        // for(int i = 0; i < (int)l.size(); ++i) {
        //     if(first == null) {
        //         first = l.get(i);
        //     } else {
        //         if(first.getCreatedAt().compareTo(l.get(i).getCreatedAt()) > 0) {
        //             first = l.get(i);
        //         }
        //     }

        //     if(latest == null) {
        //         latest = l.get(i);
        //     } else {
        //         if(latest.getCreatedAt().compareTo(l.get(i).getCreatedAt()) < 0) {
        //             latest = l.get(i);
        //         }
        //     }
        // }

        ConversationResponseDTO firstCon = first != null ? new ConversationResponseDTO(
                        first.getId(),
                        first.getMessage(),
                        first.getUser() != null ? new ConversationResponseDTO.AuthorDTO((first.getUser().getCamper() != null ? first.getUser().getCamper().getName() : first.getUser().getStaff().getName()),
                        first.getUser().getProfileType().toString()) : null,
                        first.getUser() != null && first.getUser().getId().equals(userId),
                        first.getCreatedAt().toString(),
                        first.getUpdatedAt().toString(),
                        first.getMaterials() == null? List.of() : first.getMaterials().stream().map(m -> m.getFileUrl()).toList()
                    ) : null;
        
        ConversationResponseDTO latestCon = latest != null ? new ConversationResponseDTO(
                        latest.getId(),
                        latest.getMessage(),
                        latest.getUser() != null ? new ConversationResponseDTO.AuthorDTO((latest.getUser().getCamper() != null ? latest.getUser().getCamper().getName() : latest.getUser().getStaff().getName()), latest.getUser().getProfileType().toString()) : null,
                        latest.getUser() != null && latest.getUser().getId().equals(userId),
                        latest.getCreatedAt().toString(),
                        latest.getUpdatedAt().toString(),
                        latest.getMaterials() == null? List.of() : latest.getMaterials().stream().map(m -> m.getFileUrl()).toList()
                    ) : null;

        return new BoardResponseDTO(
                board.getId(),
                board.getSubject().toString(),
                board.getTopic(),
                board.getDescription(),
                board.getCreator() != null ? (board.getCreator().getCamper() != null ? board.getCreator().getCamper().getName() : (board.getCreator().getStaff() != null ? board.getCreator().getStaff().getName() : null)) : null,
                board.getCreator() != null ? (board.getCreator().getCamper() != null ? board.getCreator().getCamper().getSurname() : (board.getCreator().getStaff() != null ? board.getCreator().getStaff().getSurname() : null)) : null,
                firstCon,
                latestCon,
                board.getResolved() != null ? board.getResolved() : false,
                // board.getCreator() != null ? board.getCreator().getId() : null,
                board.getCreator() != null ? board.getCreator().getId().equals(userId) : false, // required by frontend
                board.getCreatedAt().toString(),
                board.getUpdatedAt().toString()
        );
    }

    private Page<Board> getAllBoards(Integer page, Integer size) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findAll(pageable);
    }

    private Page<Board> getAllBoardsOnlyMe(Integer page, Integer size, Long userId) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByCreatorId(userId,pageable);
    }

    private Page<Board> getAllResolvedBoard(Integer page, Integer size, boolean resolved) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByResolved(resolved, pageable);
    }

    private Page<Board> getAllResolvedBoardBoardsOnlyMe(Integer page, Integer size, Long userId, boolean resolved) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByCreatorIdAndResolved(userId, resolved, pageable);
    }

    private Page<Board> getAllBoardsWithSpecificSubject(Integer page, Integer size, SUBJECT subject) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findBySubject(subject, pageable);
    }

    private Page<Board> getAllBoardsOnlyMeWithSpecificSubject(Integer page, Integer size, Long userId, SUBJECT subject) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByCreatorIdAndSubject(userId, subject, pageable);
    }

    private Page<Board> getAllResolvedBoardsWithSpecificSubject(Integer page, Integer size, boolean resolved, SUBJECT subject) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByResolvedAndSubject(resolved, subject, pageable);
    }

    private Page<Board> getAllResolvedBoardsOnlyMeWithSpecificSubject(Integer page, Integer size, Long userId, boolean resolved, SUBJECT subject) {
        Pageable pageable;
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(Sort.Direction.DESC, "createdAt"));
        } else {
            pageable = PageRequest.of(page, size, Sort.Direction.DESC, "createdAt");
        }
        return boardRepository.findByCreatorIdAndResolvedAndSubject(userId, resolved, subject, pageable);
    }

    @Transactional
    public GetAllBoardResponseDTO getAllBoardByQuery(Long userId,GetAllBoard_ConversationQueryDTO dto) {
        try {
            Page<Board> boardPage;
            if(dto.subject() == null) {
                if (dto.onlyMe() == null || !dto.onlyMe()) {
                    if(dto.resolved() == null) {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllBoards(null, null);
                        } else {
                            boardPage = getAllBoards(dto.page() - 1, dto.limit());
                        }
                    } else {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllResolvedBoard(null, null, dto.resolved());
                        } else {
                            boardPage = getAllResolvedBoard(dto.page() - 1, dto.limit(), dto.resolved());
                        }
                    }
                } else {
                    if(dto.resolved() == null) {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllBoardsOnlyMe(null, null, userId);
                        } else {
                            boardPage = getAllBoardsOnlyMe(dto.page()-1,dto.limit(),userId);
                        }
                    } else {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllResolvedBoardBoardsOnlyMe(null, null, userId, dto.resolved());
                        } else {
                            boardPage = getAllResolvedBoardBoardsOnlyMe(dto.page() - 1, dto.limit(), userId, dto.resolved());
                        }
                    }
                }
            } else {
                SUBJECT subject;
                try {
                    subject = SUBJECT.valueOf(dto.subject().toUpperCase());
                } catch (IllegalArgumentException e) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid subject " + dto.subject());
                }
                if (dto.onlyMe() == null || !dto.onlyMe()) {
                    if(dto.resolved() == null) {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllBoardsWithSpecificSubject(null, null, subject);
                        } else {
                            boardPage = getAllBoardsWithSpecificSubject(dto.page() - 1, dto.limit(), subject);  
                        }
                    } else {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllResolvedBoardsWithSpecificSubject(null, null, dto.resolved(), subject);
                        } else {
                            boardPage = getAllResolvedBoardsWithSpecificSubject(dto.page() - 1, dto.limit(), dto.resolved(), subject);
                        }
                    }
                } else {
                    if(dto.resolved() == null) {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllBoardsOnlyMeWithSpecificSubject(null, null, userId, subject);
                        } else {
                            boardPage = getAllBoardsOnlyMeWithSpecificSubject(dto.page()-1,dto.limit(), userId, subject);
                        }
                    } else {
                        if(dto.page() == null || dto.limit() == null) {
                            boardPage = getAllResolvedBoardsOnlyMeWithSpecificSubject(null, null, userId, dto.resolved(), subject);
                        } else {
                            boardPage = getAllResolvedBoardsOnlyMeWithSpecificSubject(dto.page() - 1, dto.limit(), userId, dto.resolved(), subject);
                        }
                    }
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

    @Transactional
    public CRU_BoardResponseDTO getSpecificBoard(Long userId, Long boardId) {
        return boardRepository.findById(boardId)
                .map(board -> convertBoardToDTO(board, userId))
                .map(dto -> new CRU_BoardResponseDTO("success", dto))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
    }

    public GetAllBoardsUpdateTimeResponseDTO getAllBoardsUpdateTime(Long userId) {
        List<BoardUpdateTimeResponseDTO> data = boardRepository.findAll()
                .stream()
                .map(board -> new BoardUpdateTimeResponseDTO(board.getId(), board.getUpdatedAt().toString()))
                .toList();
        return new GetAllBoardsUpdateTimeResponseDTO("success", data);
    }

    @Transactional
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

        apiService.postLineNotify(board, userId).subscribe();
        return new CRU_BoardResponseDTO("success",convertBoardToDTO(board, userId));
    }

    @Transactional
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

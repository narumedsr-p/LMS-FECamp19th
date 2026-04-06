package com.fecamp19.backend.controllers.interactions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.interactions.request.CreateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateBoardRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardsUpdateTimeResponseDTO;
import com.fecamp19.backend.services.interactions.BoardService;

import jakarta.validation.Valid;

@RestController
public class BoardController {
    @Autowired
    private BoardService boardService;

    @GetMapping("/api/board")
    public ResponseEntity<GetAllBoardResponseDTO> getAllBoard(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid GetAllBoard_ConversationQueryDTO params
            ) {
        Long user_id = principal.id();
        GetAllBoardResponseDTO pagedResult = boardService.getAllBoardByQuery(user_id,params);
        return ResponseEntity.status(HttpStatus.OK).body(pagedResult);
    }

    @GetMapping("/api/board/{boardId}")
    public ResponseEntity<CRU_BoardResponseDTO> getBoardById(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @PathVariable("boardId") Long boardId
    ) {
        Long user_id = principal.id();
        CRU_BoardResponseDTO result = boardService.getSpecificBoard(user_id, boardId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/api/board/update-time")
    public ResponseEntity<GetAllBoardsUpdateTimeResponseDTO> getAllBoardsUpdateTime(
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        Long userId = principal.id();
        GetAllBoardsUpdateTimeResponseDTO result = boardService.getAllBoardsUpdateTime(userId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/api/board")
    public ResponseEntity<CRU_BoardResponseDTO> createBoard(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody CreateBoardRequestDTO body
            ) {
        Long user_id = principal.id();
        CRU_BoardResponseDTO result = boardService.createBoard(user_id,body);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/api/board/{boardId}")
    public ResponseEntity<CRU_BoardResponseDTO> updateBoard(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @PathVariable("boardId") Long boardId,
            @Valid @RequestBody UpdateBoardRequestDTO body
    ) {
        Long user_id = principal.id();
        CRU_BoardResponseDTO result = boardService.updateBoard(boardId,user_id,body);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/api/board/{boardId}")
    public ResponseEntity<Void> deleteBoard(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @PathVariable("boardId") Long boardId
    ) {
        Long user_id = principal.id();
        boardService.deleteBoard(boardId,user_id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

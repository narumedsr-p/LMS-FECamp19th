package com.fecamp19.backend.controllers.interactions;

import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_InteractionQueryDTO;
import com.fecamp19.backend.dtos.interactions.response.CRU_BoardResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllBoardResponseDTO;
import com.fecamp19.backend.services.interactions.BoardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BoardController {
    @Autowired
    private BoardService boardService;

    @GetMapping("/api/board")
    public ResponseEntity<GetAllBoardResponseDTO> getAllBoard(
            @Valid GetAllBoard_InteractionQueryDTO params
            ) {
        GetAllBoardResponseDTO pagedResult = boardService.getAllBoardByQuery(params);
        return ResponseEntity.ok(pagedResult);
    }

    @GetMapping("/api/board/{boardId}")
    public ResponseEntity<CRU_BoardResponseDTO> getBoardById(
            @Valid @PathVariable("boardId") Integer boardId
    ) {
        CRU_BoardResponseDTO result = boardService.getSpecificBoard(boardId);
        return ResponseEntity.ok(result);
    }
}

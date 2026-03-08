package com.fecamp19.backend.controllers.interactions;

import com.fecamp19.backend.dtos.interactions.request.CreateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllConversationResponseDTO;
import com.fecamp19.backend.services.interactions.ConversationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ConversationController {
    @Autowired
    private ConversationService conversationService;

    @GetMapping("/api/board/{boardId}/interact")
    public ResponseEntity<GetAllConversationResponseDTO> getAllInteraction(
            @PathVariable("boardId") Long boardId,
            @Valid GetAllBoard_ConversationQueryDTO params
    ) {
        GetAllConversationResponseDTO result = conversationService.getAllConversation(boardId, params);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/api/board/{boardId}/interact")
    public ResponseEntity<CU_ConversationResponseDTO> createConversation(
            @PathVariable("boardId") Long boardId,
            @Valid @RequestBody CreateConversationRequestDTO body
            ) {
        CU_ConversationResponseDTO result = conversationService.createConversation(boardId, body);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/api/conversations/{conversationId}")
    public ResponseEntity<CU_ConversationResponseDTO> updateConversation(
            @PathVariable("conversationId") Long conversationId,
            @Valid @RequestBody UpdateConversationRequestDTO body
    ) {
        CU_ConversationResponseDTO result = conversationService.updateConversation(conversationId, body);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/api/conversations/{conversationId}")
    public ResponseEntity<Void> deleteConversation(
            @PathVariable("conversationId") Long conversationId
    ) {
        conversationService.deleteConversation(conversationId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}

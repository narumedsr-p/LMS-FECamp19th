package com.fecamp19.backend.controllers.interactions;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.interactions.request.CreateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllConversationResponseDTO;
import com.fecamp19.backend.services.interactions.ConversationService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
public class ConversationController {
    @Autowired
    private ConversationService conversationService;

    @GetMapping("/api/board/{boardId}/interact")
    public ResponseEntity<GetAllConversationResponseDTO> getAllInteraction(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable("boardId") Long boardId,
            @Valid GetAllBoard_ConversationQueryDTO params
    ) {
        Long userId = principal.id();
        GetAllConversationResponseDTO result = conversationService.getAllConversation(userId, boardId, params);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @Transactional
    @PostMapping("/api/board/{boardId}/interact")
    public ResponseEntity<CU_ConversationResponseDTO> createConversation(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable("boardId") Long boardId,
            @Valid @RequestBody CreateConversationRequestDTO body
            ) {
        Long user_id = principal.id();
        CU_ConversationResponseDTO result = conversationService.createConversation(boardId,user_id, body);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @Transactional
    @PutMapping("/api/conversations/{conversationId}")
    public ResponseEntity<CU_ConversationResponseDTO> updateConversation(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable("conversationId") Long conversationId,
            @Valid @RequestBody UpdateConversationRequestDTO body
    ) {
        Long user_id = principal.id();
        CU_ConversationResponseDTO result = conversationService.updateConversation(conversationId,user_id, body);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/api/conversations/{conversationId}")
    public ResponseEntity<Void> deleteConversation(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable("conversationId") Long conversationId
    ) {
        Long user_id = principal.id();
        conversationService.deleteConversation(conversationId,user_id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}

package com.fecamp19.backend.services.interactions;

import com.fecamp19.backend.dtos.interactions.request.CreateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllConversationResponseDTO;
import com.fecamp19.backend.repositories.interaction.ConversationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConversationService {
    @Autowired
    private ConversationRepository conversationRepository;

    public GetAllConversationResponseDTO getAllConversation(Long boardId, GetAllBoard_ConversationQueryDTO params) {
        return null;
    }

    public CU_ConversationResponseDTO createConversation(Long boardId, CreateConversationRequestDTO body) {
        return null;
    }

    public CU_ConversationResponseDTO updateConversation(Long conversationId, UpdateConversationRequestDTO body) {
        return null;
    }

    public void  deleteConversation(Long conversationId) {
    }
}

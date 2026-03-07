package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.ConversationResponseDTO;

import java.util.List;

public record CU_InteractionResponseDTO(
        String status,
        List<ConversationResponseDTO> data
) {}

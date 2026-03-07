package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.ConversationResponseDTO;

public record CU_ConversationResponseDTO(
        String status,
        ConversationResponseDTO data
) {}

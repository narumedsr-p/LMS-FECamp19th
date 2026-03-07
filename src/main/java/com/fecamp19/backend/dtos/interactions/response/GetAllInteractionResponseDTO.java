package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.MetaDTO;

import java.util.List;

public record GetAllInteractionResponseDTO (
     String status,
     List<ConversationResponseDTO> data,
     MetaDTO meta
){}

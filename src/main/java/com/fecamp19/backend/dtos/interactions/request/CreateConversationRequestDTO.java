package com.fecamp19.backend.dtos.interactions.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public record CreateConversationRequestDTO(
        // @NotBlank(message = "Message is required and cannot be blank")
        String message,
        List<MultipartFile> multipartFiles
) {}

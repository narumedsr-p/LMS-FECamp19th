package com.fecamp19.backend.dtos.classroom.response;

public record PresignedUrlResponseDTO(
        String uploadUrl,
        String fileKey,
        String fileUrl
) {}

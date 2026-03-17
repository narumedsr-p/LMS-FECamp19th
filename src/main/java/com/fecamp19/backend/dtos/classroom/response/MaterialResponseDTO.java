package com.fecamp19.backend.dtos.classroom.response;

import java.time.LocalDateTime;

public record MaterialResponseDTO(
    Long materialId,
    Long classId,
    String title,
    String description,
    String fileName,
    String fileType,
    int fileSize,
    String fileUrl,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

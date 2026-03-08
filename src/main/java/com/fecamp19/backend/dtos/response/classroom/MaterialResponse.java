package com.fecamp19.backend.dtos.response.classroom;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public record MaterialResponse (
    String materialId,
    String classId,
    String title,
    String description,
    String fileName,
    String fileType,
    int fileSize,
    String fileUrl,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

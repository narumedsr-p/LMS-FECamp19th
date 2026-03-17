package com.fecamp19.backend.dtos.classroom.response;

import com.fecamp19.backend.enums.SUBJECT;

import java.time.LocalDateTime;

public record AnnouncementResponseDTO(
    Long announcementId,
    Long baanId,
    String baan,
    Long classId,
    SUBJECT subject,
    String topic,
    String message,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

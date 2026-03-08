package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public record AnnouncementResponse (
    String announcementId,
    String baanId,
    String baan,
    String classId,
    SUBJECT subject,
    String topic,
    String message,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

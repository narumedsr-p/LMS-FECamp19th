package com.fecamp19.backend.dtos.response.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnouncementResponse {
    private Long announcementId;
    private Long baanId;
    private String baan;
    private Long classId;
    private SUBJECT subject;
    private String topic;
    private String message;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

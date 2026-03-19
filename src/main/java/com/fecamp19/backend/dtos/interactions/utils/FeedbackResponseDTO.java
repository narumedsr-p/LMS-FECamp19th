package com.fecamp19.backend.dtos.interactions.utils;

public record FeedbackResponseDTO (
    Long feedbackId,
    String title,
    String description,
    Long classId,
    String updatedAt
) {}

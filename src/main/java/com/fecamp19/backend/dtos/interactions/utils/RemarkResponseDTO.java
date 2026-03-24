package com.fecamp19.backend.dtos.interactions.utils;

public record RemarkResponseDTO (
    Long remarkId,
    Long staffId,
    Long camperId,
    String staffNickname,
    String note,
    String createdAt
) {}

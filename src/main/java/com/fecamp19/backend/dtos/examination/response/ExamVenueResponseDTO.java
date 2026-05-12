package com.fecamp19.backend.dtos.examination.response;

public record ExamVenueResponseDTO(
        String examId,
        String building,
        String room,
        Integer seat
) {}

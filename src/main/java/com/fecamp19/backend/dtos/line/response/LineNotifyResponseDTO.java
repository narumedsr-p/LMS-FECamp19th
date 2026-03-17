package com.fecamp19.backend.dtos.line.response;

import java.util.List;

public record LineNotifyResponseDTO(
    String status,
    String message,
    List<String> missingFields,
    String errorCode
) {}

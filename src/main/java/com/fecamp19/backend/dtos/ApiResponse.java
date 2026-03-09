package com.fecamp19.backend.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        String status,
        String message,
        T data,
        String timestamp,
        Object meta
) {

    public ApiResponse(String status, T data) {
        this(status, null, data, java.time.Instant.now().toString(), null);
    }

}

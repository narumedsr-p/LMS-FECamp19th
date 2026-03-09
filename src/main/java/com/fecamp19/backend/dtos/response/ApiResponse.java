package com.fecamp19.backend.dtos.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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

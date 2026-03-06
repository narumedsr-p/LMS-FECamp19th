package com.fecamp19.backend.dtos.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) // Include only non-null fields
public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private String timestamp; // For debug
    private Object meta;

    public ApiResponse(String status, T data) {
        this.status = status;
        this.data = data;
        this.timestamp = java.time.Instant.now().toString();
    }
}

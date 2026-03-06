package com.fecamp19.backend.dtos.request.classroom;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeleteAnnouncementRequest {
    @NotEmpty
    private List<String> announcementIds;
}

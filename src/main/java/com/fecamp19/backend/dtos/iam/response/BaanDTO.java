package com.fecamp19.backend.dtos.iam.response;

import lombok.Builder;

@Builder
public record BaanDTO(
        Long baan_id,
        String baan_name
) {
}

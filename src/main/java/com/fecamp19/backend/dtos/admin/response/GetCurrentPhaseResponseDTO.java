package com.fecamp19.backend.dtos.admin.response;

public record GetCurrentPhaseResponseDTO(
        String status,
        String currentPhase
) {
}

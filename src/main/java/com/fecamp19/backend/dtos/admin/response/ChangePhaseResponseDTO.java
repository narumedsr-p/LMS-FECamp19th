package com.fecamp19.backend.dtos.admin.response;

public record ChangePhaseResponseDTO (
        String status,
        String before_phase,
        String current_phase
){
}

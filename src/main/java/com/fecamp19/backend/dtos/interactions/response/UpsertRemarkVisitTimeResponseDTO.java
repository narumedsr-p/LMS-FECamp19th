package com.fecamp19.backend.dtos.interactions.response;

import com.fecamp19.backend.dtos.interactions.utils.RemarkVisitTimeDTO;

public record UpsertRemarkVisitTimeResponseDTO (
    String status, 
    RemarkVisitTimeDTO data
) {}

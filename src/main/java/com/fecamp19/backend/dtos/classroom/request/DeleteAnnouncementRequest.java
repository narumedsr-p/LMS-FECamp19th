package com.fecamp19.backend.dtos.classroom.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record DeleteAnnouncementRequest (
    @NotEmpty
    List<Long> announcementIds
) {}

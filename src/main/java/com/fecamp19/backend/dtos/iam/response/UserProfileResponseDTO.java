package com.fecamp19.backend.dtos.iam.response;

public sealed interface UserProfileResponseDTO permits CamperProfileDTO, StaffProfileDTO{
    String profileType();
}


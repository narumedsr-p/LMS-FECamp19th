package com.fecamp19.backend.dtos.iam.response;

import lombok.Builder;

@Builder
public record StaffProfileDTO (
        String profileType,
        Long userId,
        BaanDTO baan,
        String gender,
        String name,
        String surname,
        String nickname,
        String contactTel,
        String contactEmail,
        String idLine,
        Integer feYear,
        String engineerDepartment,
        String medicine,
        String medicalCondition,
        String drugAllergy,
        String foodInfo,
        String shirtSize
) implements UserProfileResponseDTO { }

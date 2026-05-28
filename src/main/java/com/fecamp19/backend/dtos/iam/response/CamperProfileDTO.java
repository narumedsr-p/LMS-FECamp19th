package com.fecamp19.backend.dtos.iam.response;

import lombok.Builder;

@Builder
public record CamperProfileDTO (
        String profileType,
        Long userId,
        BaanDTO baan,
        String gender,
        String name,
        String surname,
        String nickname,
        String examId,
        String contactTel,
        String parentTel,
        String parentRelation,
        String school,
        String contactEmail,
        String idLine,
        String medicine,
        String medicalCondition,
        String drugAllergy,
        String foodInfo,
        String shirtSize,
        String certificate,
        String topCertificate,
        Long totalRemarks,
        Long unreadRemarks
) implements UserProfileResponseDTO { }

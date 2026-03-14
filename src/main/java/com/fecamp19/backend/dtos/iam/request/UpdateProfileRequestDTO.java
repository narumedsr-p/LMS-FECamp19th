package com.fecamp19.backend.dtos.iam.request;

public record UpdateProfileRequestDTO(
        String profileType,
        Long userId,
//        String name,
//        String surname,
        String nickname,
        String contactEmail,
//        String idLine,
//        String medicine,
//        String medicalCondition,
//        String drugAllergy,
//        String foodInfo,
//        String shirtSize,

        // Camper Only
        String parentTel,
        String parentRelation,
        String school,
//        String certificate,

        // Staff Only
        String contactTel
//        Integer feYear,
//        String engineerDepartment
) {}
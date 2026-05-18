package com.fecamp19.backend.dtos.iam.response;

import com.fecamp19.backend.enums.PROFILETYPE;

import java.util.List;

public record UserDataLoginDTO (
        String username,
        List<String> roles,
        PROFILETYPE profileType,
        Long baanId,
        Long userId
){
}

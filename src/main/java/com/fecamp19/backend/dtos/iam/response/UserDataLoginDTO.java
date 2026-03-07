package com.fecamp19.backend.dtos.iam.response;

import java.util.List;

public record UserDataLoginDTO (
        String username,
        List<String> roles
){
}

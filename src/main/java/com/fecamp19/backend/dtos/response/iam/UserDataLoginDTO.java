package com.fecamp19.backend.dtos.response.iam;

import java.util.List;

public record UserDataLoginDTO (
        String username,
        List<String> roles
){
}

package com.fecamp19.backend.controllers.admin;

import com.fecamp19.backend.dtos.admin.request.ChangePasswordUserRequestDTO;
import com.fecamp19.backend.dtos.admin.request.CreateUserRequestDTO;
import com.fecamp19.backend.dtos.admin.response.ChangePasswordUserResponseDTO;
import com.fecamp19.backend.dtos.admin.response.CreateUserResponseDTO;
import com.fecamp19.backend.services.admin.UserAdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserAdminController {
    @Autowired
    private UserAdminService userAdminService;

    @PutMapping("/api/admin/users/{userId}/password")
    public ResponseEntity<ChangePasswordUserResponseDTO> changePassword(
            @Valid @RequestBody ChangePasswordUserRequestDTO body,
            @PathVariable Long userId
    ) {
        ChangePasswordUserResponseDTO result = userAdminService.changePassword(userId,body.new_password());
        return ResponseEntity.ok(result);
    }

    // TODO
    @PostMapping("/api/admin/users")
    public ResponseEntity<CreateUserResponseDTO> createUser(
            @Valid @RequestBody CreateUserRequestDTO body
    ) {
        CreateUserResponseDTO result = userAdminService.createUser(body);
        return ResponseEntity.ok(result);
    }
}

package com.fecamp19.backend.controllers.iam;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.iam.request.LinkLineRequestDTO;
import com.fecamp19.backend.dtos.iam.request.UpdateProfileRequestDTO;
import com.fecamp19.backend.dtos.iam.response.LinkLineResponseDTO;
import com.fecamp19.backend.dtos.iam.response.UserProfileResponseDTO;
import com.fecamp19.backend.services.iam.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserProfileController {
    @Autowired
    private UserProfileService userProfileService;

    @GetMapping("/api/profile/me")
    public ResponseEntity<UserProfileResponseDTO> getCurrentUserProfile(
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        Long user_id = principal.id();
        UserProfileResponseDTO result = userProfileService.getProfile(user_id);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/api/profile/me")
    public ResponseEntity<UserProfileResponseDTO> updateProfile(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody UpdateProfileRequestDTO body
    ) {
        Long user_id = principal.id();
        UserProfileResponseDTO result = userProfileService.updateProfile(user_id,body);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/api/line/users")
    public ResponseEntity<LinkLineResponseDTO> addLine(
            @Valid @RequestBody LinkLineRequestDTO body
    ) {
        LinkLineResponseDTO result = userProfileService.linkLine(body);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}

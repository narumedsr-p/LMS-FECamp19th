package com.fecamp19.backend.controllers.iam;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.iam.request.LoginRequestDTO;
import com.fecamp19.backend.dtos.iam.response.LoginResponseDTO;
import com.fecamp19.backend.dtos.iam.response.LogoutResponseDTO;
import com.fecamp19.backend.dtos.iam.response.UserDataLoginDTO;
import com.fecamp19.backend.dtos.iam.response.UserProfileResponseDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateBoardRequestDTO;
import com.fecamp19.backend.services.iam.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @Autowired
    private AuthService authService;

    @GetMapping("/api/csrf")
    public CsrfToken getCsrfToken(CsrfToken token) {
        return token;
    }

    @PostMapping("/api/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO loginRequest,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        LoginResponseDTO result = authService.login(loginRequest, request, response);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/api/auth/me")
    public ResponseEntity<UserDataLoginDTO> getCurrentUser(
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        UserDataLoginDTO result = authService.authMe(principal);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/api/logout")
    public ResponseEntity<LogoutResponseDTO> logout(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication auth
    ) {
        LogoutResponseDTO result = authService.logout(request,response,auth);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}

package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.iam.request.LoginRequestDTO;
import com.fecamp19.backend.dtos.iam.request.UpdateProfileRequestDTO;
import com.fecamp19.backend.dtos.iam.response.*;
import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CamperRepository camperRepository;

    @Autowired
    private StaffRepository staffRepository;

    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    public LoginResponseDTO login(
            LoginRequestDTO loginRequest,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password())
            );

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(auth);
            SecurityContextHolder.setContext(context);
            securityContextRepository.saveContext(context, request, response);

            List<String> roles = auth.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            Long baanId;
            User user = userRepository.findByUsername(auth.getName())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
            if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
                baanId = user.getCamper().getBaan().getId();
            } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
                baanId = user.getStaff().getBaan().getId();
            } else  {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
            }

            UserDataLoginDTO userData = new UserDataLoginDTO(
                    auth.getName(),
                    roles,
                    user.getProfileType(),
                    baanId,
                    user.getId()
            );


            return new LoginResponseDTO(
                    "success",
                    "Login Successful",
                    userData,
                    java.time.Instant.now().toString()
            );
        } catch (BadCredentialsException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        } catch (DisabledException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User account is disabled");
        } catch (AuthenticationException e) {
            throw new  ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication failed");
        }
    }

    public UserDataLoginDTO authMe(UserPrincipal principal) {
        // Principal is null if session expired or not login
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not authenticated");
        }

        List<String> roles = principal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        Long baanId;
        User user = userRepository.findByUsername(principal.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
            baanId = user.getCamper().getBaan().getId();
        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            baanId = user.getStaff().getBaan().getId();
        } else  {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
        }

        UserDataLoginDTO userData = new UserDataLoginDTO(
                principal.getUsername(),
                roles,
                user.getProfileType(),
                baanId,
                user.getId()
        );

        return userData;
    }

    public LogoutResponseDTO logout(HttpServletRequest request,HttpServletResponse response,Authentication auth) {
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }
        return new LogoutResponseDTO("success","Logged out successfully");
    }
}

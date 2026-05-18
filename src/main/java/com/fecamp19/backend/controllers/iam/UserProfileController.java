package com.fecamp19.backend.controllers.iam;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.iam.request.LinkLineRequestDTO;
import com.fecamp19.backend.dtos.iam.request.UpdateProfileRequestDTO;
import com.fecamp19.backend.dtos.iam.response.LinkLineResponseDTO;
import com.fecamp19.backend.dtos.iam.response.UserProfileResponseDTO;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.services.iam.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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

    @GetMapping("/api/v1/campers")
    public ResponseEntity<ApiResponse<List<UserProfileResponseDTO>>> findCampers(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) Long baanId,
            @RequestParam(defaultValue = "") String searchString,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortByOrder,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        boolean isAdmin = principal.getAuthorities().stream()
                .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
        boolean isInfoStaff = principal.getAuthorities().stream()
                .anyMatch(a -> "ROLE_INFO_STAFF".equals(a.getAuthority()));
        boolean isBaanStaff = principal.getAuthorities().stream()
                .anyMatch(a -> "ROLE_BAAN_STAFF".equals(a.getAuthority()));

        if (!(isAdmin || isInfoStaff || isBaanStaff)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No permission.");
        }

        if (isBaanStaff && !isAdmin && !isInfoStaff) {
            Staff staff = userProfileService.findStaffById(principal.id())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "Staff profile not found."));

            if (staff.getBaan() == null) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not assigned to this baan.");
            }
            
            Long staffBaanId = staff.getBaan().getId();
            if (baanId == null) {
                baanId = staffBaanId;
            } else if (!baanId.equals(staffBaanId)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not assigned to this baan.");
            }
        }

        Page<UserProfileResponseDTO> result = userProfileService.findCampers(
                principal.id(), baanId, searchString, sortBy, sortByOrder, page - 1, limit);
        return ResponseEntity.ok(ApiResponse.<List<UserProfileResponseDTO>>builder()
                .status("success")
                .data(result.getContent())
                .meta(Map.of(
                        "totalItems", result.getTotalElements(),
                        "limit", result.getSize(),
                        "totalPages", result.getTotalPages(),
                        "currentPage", result.getNumber() + 1
                ))
                .build()
        );
    }

    @GetMapping("/api/v1/staffs")
    public ResponseEntity<ApiResponse<List<UserProfileResponseDTO>>> findStaffs(
            // Supports both `baanId=1&baanId=2` and single `baanId=1` (Spring will treat them as list values)
            @RequestParam(required = false, name = "baanIds") List<Long> baanIds,
            // Supports both `role=Board&role=Register` and single `role=Board`
            @RequestParam(required = false, name = "roles") List<String> roleNames,
            @RequestParam(defaultValue = "") String searchString,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortByOrder,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        Page<UserProfileResponseDTO> result = userProfileService.findStaffs(
                baanIds,
                roleNames,
                searchString,
                sortBy,
                sortByOrder,
                page - 1,
                limit
        );
        return ResponseEntity.ok(ApiResponse.<List<UserProfileResponseDTO>>builder()
                .status("success")
                .data(result.getContent())
                .meta(Map.of(
                        "totalItems", result.getTotalElements(),
                        "limit", result.getSize(),
                        "totalPages", result.getTotalPages(),
                        "currentPage", result.getNumber() + 1
                ))
                .build()
        );
    }
}

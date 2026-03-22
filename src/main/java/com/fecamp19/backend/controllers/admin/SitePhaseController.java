package com.fecamp19.backend.controllers.admin;

import com.fecamp19.backend.dtos.admin.request.ChangePhaseRequestDTO;
import com.fecamp19.backend.dtos.admin.response.ChangePhaseResponseDTO;
import com.fecamp19.backend.dtos.admin.response.GetCurrentPhaseResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.models.admin.SitePhase;
import com.fecamp19.backend.repositories.admin.SitePhaseRepository;
import com.fecamp19.backend.services.admin.SitePhaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SitePhaseController {
    @Autowired
    private SitePhaseService sitePhaseService;

    @GetMapping("/api/admin/phase")
    public ResponseEntity<GetCurrentPhaseResponseDTO> getPhase() {
        GetCurrentPhaseResponseDTO result = sitePhaseService.getCurrentPhase();
        return ResponseEntity.ok(result);
    }

    @PutMapping({"/api/admin/phase"})
    public ResponseEntity<ChangePhaseResponseDTO> updatePhase(
            @Valid @RequestBody ChangePhaseRequestDTO body,
            @AuthenticationPrincipal UserPrincipal principal
            ) {
        Long user_id = principal.id();
        ChangePhaseResponseDTO result = sitePhaseService.updatePhase(user_id,body.new_phase(),body.password());
        return ResponseEntity.ok(result);
    }
}

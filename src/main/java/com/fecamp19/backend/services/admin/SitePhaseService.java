package com.fecamp19.backend.services.admin;

import com.fecamp19.backend.dtos.admin.response.ChangePhaseResponseDTO;
import com.fecamp19.backend.dtos.admin.response.GetCurrentPhaseResponseDTO;
import com.fecamp19.backend.models.admin.SitePhase;
import com.fecamp19.backend.models.admin.SitePhaseLog;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.admin.SitePhaseLogRepository;
import com.fecamp19.backend.repositories.admin.SitePhaseRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SitePhaseService {
    @Autowired
    private SitePhaseRepository sitePhaseRepository;

    @Autowired
    private SitePhaseLogRepository sitePhaseLogRepository;

    @Autowired
    private UserRepository userRepository;

    public GetCurrentPhaseResponseDTO getCurrentPhase() {
        SitePhase sitePhase = sitePhaseRepository.findByIsActiveTrue()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Active SitePhase not found"));
        return new GetCurrentPhaseResponseDTO("success",sitePhase.getPhaseName());
    }

    public ChangePhaseResponseDTO updatePhase(Long user_id,String new_phase,String password) {
        SitePhase activeSitePhase = sitePhaseRepository.findByIsActiveTrue()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Active SitePhase not found"));
        SitePhase newSitePhase = sitePhaseRepository.findByPhaseName(new_phase)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "New SitePhase not found"));
        if (!newSitePhase.getPassword().equals(password)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        activeSitePhase.setIsActive(false);
        sitePhaseRepository.save(activeSitePhase);
        newSitePhase.setIsActive(true);
        sitePhaseRepository.save(newSitePhase);
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        SitePhaseLog sitePhaseLog = SitePhaseLog.builder()
                .fromPhase(activeSitePhase)
                .toPhase(newSitePhase)
                .changedBy(user)
                .build();
        sitePhaseLogRepository.save(sitePhaseLog);
        return new ChangePhaseResponseDTO("success",activeSitePhase.getPhaseName(),newSitePhase.getPhaseName());
    }
}

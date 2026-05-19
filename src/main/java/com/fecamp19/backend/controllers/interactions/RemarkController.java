package com.fecamp19.backend.controllers.interactions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.dtos.interactions.request.CreateRemarkRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllRemarkQueryDTO;
import com.fecamp19.backend.dtos.interactions.response.CreateRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetCountRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.UpsertRemarkVisitTimeResponseDTO;
import com.fecamp19.backend.services.interactions.RemarkService;

import jakarta.validation.Valid;



@RestController
public class rRemarkController {
    @Autowired
    private RemarkService remarkService;

    @GetMapping("/api/v1/campers/{camperId}/remarks")
    public ResponseEntity<GetAllRemarkResponseDTO> getAllRemarks(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("camperId") Long camperId,
        @Valid GetAllRemarkQueryDTO query
    ) {
        Long userId = principal.id();
        GetAllRemarkResponseDTO result = remarkService.getAllRemarks(userId, camperId, query);
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/api/v1/campers/{camperId}/count-remarks")
    public ResponseEntity<GetCountRemarkResponseDTO> getCountRemarks(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("camperId") Long camperId
    ) {
        Long userId = principal.id();
        GetCountRemarkResponseDTO result = remarkService.countRemarks(userId, camperId);
        return ResponseEntity.status(200).body(result);
    }
    

    @PostMapping("/api/v1/campers/{camperId}/remarks")
    public ResponseEntity<CreateRemarkResponseDTO> createRemark(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("camperId") Long camperId,
        @Valid @RequestBody CreateRemarkRequestDTO body
    ) {
        Long userId = principal.id();
        CreateRemarkResponseDTO result = remarkService.createRemark(userId, camperId, body);
        return ResponseEntity.status(201).body(result);
    }
    
    @DeleteMapping("/api/v1/remarks/{remarkId}")
    public void deleteMethodName(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("remarkId") Long remarkId
    ) {
        Long userId = principal.id();
        remarkService.deleteRemark(userId, remarkId);
        return;
    }

    @PutMapping("/api/v1/campers/{camperId}/remark-visit-time")
    public ResponseEntity<UpsertRemarkVisitTimeResponseDTO> upsertRemarkVisitTime(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("camperId") Long camperId
    ) {
        Long userId = principal.id();
        UpsertRemarkVisitTimeResponseDTO result = remarkService.upsertRemark(userId, camperId);
        return ResponseEntity.status(200).body(result);
    }
    
}

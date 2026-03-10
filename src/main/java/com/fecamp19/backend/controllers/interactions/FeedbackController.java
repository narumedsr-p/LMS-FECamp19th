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
import com.fecamp19.backend.dtos.interactions.request.CreateFeedbackRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateFeedbackRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_FeedbackResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllFeedbackResponseDTO;
import com.fecamp19.backend.services.interactions.FeedbackService;

import jakarta.validation.Valid;

@RestController
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;
    
    @GetMapping("/api/feedbacks")
    public ResponseEntity<GetAllFeedbackResponseDTO> getAllFeedbacks(
        @AuthenticationPrincipal UserPrincipal principal
    ) {
        Long userId = principal.id();
        GetAllFeedbackResponseDTO result = feedbackService.getAllFeedbacks(userId);
        return ResponseEntity.status(200).body(result);
    }
    
    @PostMapping("/api/feedbacks")
    public ResponseEntity<CU_FeedbackResponseDTO> createFeedback(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @RequestBody CreateFeedbackRequestDTO body 
    ) {
        Long userId = principal.id();
        CU_FeedbackResponseDTO result = feedbackService.createFeedback(userId, body);
        return ResponseEntity.status(201).body(result);
    }

    @PutMapping("/api/feedbacks/{feedbackId}")
    public ResponseEntity<CU_FeedbackResponseDTO> updateFeedback(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("feedbackId") Long feedbackId,
        @Valid @RequestBody UpdateFeedbackRequestDTO body
    ) {
        Long userId = principal.id();
        CU_FeedbackResponseDTO result = feedbackService.updateFeedback(userId, feedbackId, body);
        return ResponseEntity.status(200).body(result);
    }

    @DeleteMapping("/api/feedbacks/{feedbackId}")
    public void deleteMethodName(
        @AuthenticationPrincipal UserPrincipal principal,
        @Valid @PathVariable("feedbackId") Long feedbackId
    ) {
        Long userId = principal.id();
        feedbackService.deleteFeedback(userId, feedbackId);
    }
    
}

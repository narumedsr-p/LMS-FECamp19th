package com.fecamp19.backend.controllers.examination;

import java.util.List;

import com.fecamp19.backend.dtos.iam.UserPrincipal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.response.ScoreListResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.services.examination.ScoreService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ScoreController {

    private final ScoreService scoreService;

    @GetMapping("/exams/me/scores")
    public ResponseEntity<ApiResponse<List<ScoreListResponseDTO>>> getScores(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) TESTTYPE testType,
            @RequestParam(required = false) SUBJECT subject) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                scoreService.getScoresByCamperId(principal.id(), testType, subject)));
    }
}
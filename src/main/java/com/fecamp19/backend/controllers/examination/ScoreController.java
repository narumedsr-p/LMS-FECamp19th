package com.fecamp19.backend.controllers.examination;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
     
    @PreAuthorize("authentication.principal.id.equals(#camperId) or hasAuthority('FULL_ACCESS') or hasAuthority('VIEW_ALL_STATS')")
@GetMapping("/exams/{camperId}/scores")
public ResponseEntity<ApiResponse<List<ScoreListResponseDTO>>> getScoresByCamper(
        @PathVariable Long camperId,
        @RequestParam(required = false) TESTTYPE testType,
        @RequestParam(required = false) SUBJECT subject) {
    return ResponseEntity.ok(new ApiResponse<>("success",
            scoreService.getScoresByCamper(camperId, testType, subject)));
}
}



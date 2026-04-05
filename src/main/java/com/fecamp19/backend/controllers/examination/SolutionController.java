package com.fecamp19.backend.controllers.examination;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.request.UploadSolutionRequestDTO;
import com.fecamp19.backend.dtos.examination.response.SolutionListResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.services.examination.SolutionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SolutionController {

    private final SolutionService solutionService;

//    @PreAuthorize("hasAuthority('FULL_ACCESS') or hasAuthority('VIEW_ALL_STATS') or hasAuthority('VIEW_OWN_SCORE')")
    @GetMapping("/exams/solutions")
    public ResponseEntity<ApiResponse<List<SolutionListResponseDTO>>> getSolutionsByCamper(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) TESTTYPE testType,
            @RequestParam(required = false) SUBJECT subject) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                solutionService.getSolutions(principal.id(), testType, subject)));
    }

//    @PreAuthorize("hasAuthority('UPLOAD_EXAM_SOLUTION') or hasAuthority('FULL_ACCESS')")
    @PostMapping("/exams/solutions")
    public ResponseEntity<ApiResponse<String>> uploadExam(@Valid @RequestBody UploadSolutionRequestDTO request) {
         Authentication auth = SecurityContextHolder.getContext().getAuthentication();
          System.out.println("AUTH = " + auth);
        System.out.println("AUTHORITIES = " + auth.getAuthorities());

        solutionService.uploadExam(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", "Solution uploaded successfully"));
    }
}
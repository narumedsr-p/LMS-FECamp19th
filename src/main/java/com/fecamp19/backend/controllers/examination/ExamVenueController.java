package com.fecamp19.backend.controllers.examination;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.response.ExamVenueResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.services.examination.ExamVenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ExamVenueController {

    private final ExamVenueService examVenueService;

    @GetMapping("/exams/me/venue")
    public ResponseEntity<ApiResponse<ExamVenueResponseDTO>> getSolutionsByCamper(
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                examVenueService.getExamVenueByCamperId(principal.id())
        ));
    }
}
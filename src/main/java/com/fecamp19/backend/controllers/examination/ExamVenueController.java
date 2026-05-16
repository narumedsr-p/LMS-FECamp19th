package com.fecamp19.backend.controllers.examination;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.response.ExamVenueResponseDTO;
import com.fecamp19.backend.dtos.examination.response.ExamVenueUploadResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.services.examination.ExamVenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ExamVenueController {

    private final ExamVenueService examVenueService;

    @GetMapping("/exams/me/venue")
    public ResponseEntity<ApiResponse<List<ExamVenueResponseDTO>>> getCamperExamVenue(
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                examVenueService.getExamVenueByCamperId(principal.id())
        ));
    }

    @PreAuthorize("hasAuthority('UPLOAD_EXAM_VENUE') or hasAuthority('FULL_ACCESS')")
    @PostMapping("exams/venue/upload")
    public ResponseEntity<ApiResponse<ExamVenueUploadResponseDTO>> uploadExamVenueCsv(
            @RequestPart("file") MultipartFile file
    ) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                examVenueService.importCsv(file)
        ));
    }
}
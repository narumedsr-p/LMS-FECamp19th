package com.fecamp19.backend.controllers.examination;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.response.CamperAnswerListResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.services.examination.CamperAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CamperAnswerController {

    private final CamperAnswerService camperAnswerService;

    @GetMapping("/exams/me/answers")
    public ResponseEntity<ApiResponse<List<CamperAnswerListResponseDTO>>> getCamperAnswer(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) TESTTYPE testType,
            @RequestParam(required = false) SUBJECT subject) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                camperAnswerService.getAnswersByCamperId(principal.id(), testType, subject)));
    }
}
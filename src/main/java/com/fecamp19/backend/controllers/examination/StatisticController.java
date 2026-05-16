package com.fecamp19.backend.controllers.examination;

import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.examination.response.CamperStatisticsResponseDTO;
import com.fecamp19.backend.dtos.examination.response.StatisticsResponseDTO;
import com.fecamp19.backend.dtos.iam.UserPrincipal;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.services.examination.StatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class  StatisticController {

    private final StatisticService statisticService;

    @GetMapping("/exams/me/statistics")
    public ResponseEntity<ApiResponse<CamperStatisticsResponseDTO>> getCamperStatistics(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = true) TESTTYPE testType,
            @RequestParam(required = true) SUBJECT subject) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                statisticService.getStatisticsByCamperId(principal.id(), testType, subject)));
    }

    @GetMapping("/exams/statistics")
    public ResponseEntity<ApiResponse<StatisticsResponseDTO>> getStatistics(
            @RequestParam(required = true) TESTTYPE testType,
            @RequestParam(required = true) SUBJECT subject) {
        return ResponseEntity.ok(new ApiResponse<>("success",
                statisticService.getStatistics(testType, subject)));
    }

}
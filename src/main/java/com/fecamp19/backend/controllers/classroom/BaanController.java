package com.fecamp19.backend.controllers.classroom;

import java.util.List;

import com.fecamp19.backend.dtos.classroom.ClassroomDtoMapper;
import com.fecamp19.backend.dtos.request.iam.UserPrincipal;
import com.fecamp19.backend.models.classroom.Baan;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.response.ApiResponse;
import com.fecamp19.backend.dtos.classroom.response.BaanResponse;
import com.fecamp19.backend.services.classroom.BaanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class BaanController {

    private final BaanService baanService;
    
    // 2.1 Get all Baans [for staffs] and specific Baans (for staffs and campers)
    // GET /api/v1/baans?baanId=xxx&sortByOrder=asc
    // - baanId
    //    if(!baanId && user == staff) return All Baans
    //    if(!baanId && user == camper) return Camper’s Baan
    //    if(baanId && user == staff) return that Baan

    @GetMapping("/baans")
    public ResponseEntity<ApiResponse<List<BaanResponse>>> getBaans(
        @AuthenticationPrincipal UserPrincipal principal,
        @RequestParam(required = false) Long baanId,
        @RequestParam(defaultValue = "asc") String sortByOrder) {

        // This service handles getting all baans for staff and specific baan for camper
        List<Baan> data = baanService.getBaansForCurrentUser(baanId, principal.id(), sortByOrder);

        return ResponseEntity.ok(new ApiResponse<>("success", ClassroomDtoMapper.toBaanResponseList(data)));
    }
}

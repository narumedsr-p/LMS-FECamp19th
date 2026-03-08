package com.fecamp19.backend.controllers.classroom;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.request.classroom.CreateClassroomRequest;
import com.fecamp19.backend.dtos.response.ApiResponse;
import com.fecamp19.backend.dtos.response.classroom.BaanResponse;
import com.fecamp19.backend.dtos.response.classroom.ClassroomResponse;
import com.fecamp19.backend.services.classroom.BaanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/baans")
@RequiredArgsConstructor
public class BaanController {

    private final BaanService baanService;
    
    // 2.1 Get all Baans [for staffs] and specific Baans (for staffs and campers)
    // GET /api/v1/baans?baanId=xxx&sortByOrder=asc
    // - baanId
    //    if(!baanId && user == staff) return All Baans
    //    if(!baanId && user == camper) return Camper’s Baan
    //    if(baanId && user == staff) return that Baan

    @GetMapping
    public ResponseEntity<ApiResponse<List<BaanResponse>>> getBaans(
        @RequestParam(required = false) Long baanId,
        @RequestParam(defaultValue = "asc") String sortByOrder) {
        
        // This service handles getting all baans for staff and specific baan for camper
        List<BaanResponse> data = baanService.getBaansForCurrentUser(baanId, sortByOrder);

        return ResponseEntity.ok(new ApiResponse<>("success", data));
    }

    // 2.3. Get classrooms by BaanID
    // GET /api/v1/baans/{baanId}/classrooms
    @GetMapping("/{baanId}/classrooms")
    public ResponseEntity<ApiResponse<List<ClassroomResponse>>> getClassroomsByBaan(
        @PathVariable Long baanId,
        @RequestParam(required = false) String subject,
        @RequestParam(defaultValue = "asc") String sortByOrder) {
        
        // The service handles finding classrooms associated with this Baan ID
        List<ClassroomResponse> classrooms = baanService.getClassroomsByBaanId(baanId, subject, sortByOrder);
        
        return ResponseEntity.ok(new ApiResponse<>("success", classrooms));
    }

    // 2.4 Create classroom for specific Baan
    // POST /api/v1/baans/{baanId}/classrooms
    @PostMapping("/{baanId}/classrooms")
    public ResponseEntity<ApiResponse<Object>> createClassroom(
        @PathVariable Long baanId,
        @RequestBody CreateClassroomRequest classroomRequest) { 
    
        // This service handles creating classroom for that baanId
        ClassroomResponse newClassroom = baanService.createNewClassroom(baanId, classroomRequest.getSubject());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", newClassroom));
    }
}

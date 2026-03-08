package com.fecamp19.backend.controllers.classroom;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.response.ApiResponse;
import com.fecamp19.backend.dtos.response.classroom.ClassroomResponse;
import com.fecamp19.backend.services.classroom.ClassroomService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("api/v1/classrooms")
@RequiredArgsConstructor
public class ClassroomController {
    
    private final ClassroomService classroomService;

    // 2.2 Get classroom by ID
    // GET /api/v1/classrooms/:classId
    @GetMapping("/{classId}")
    public ResponseEntity<ApiResponse<ClassroomResponse>> findClassroomById(
        @PathVariable Long classId) {
        
        ClassroomResponse classroomResponse = classroomService.findClassroomById(classId);
        return ResponseEntity.ok(new ApiResponse<>("success", classroomResponse));
    }
    
    
}

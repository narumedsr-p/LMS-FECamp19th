package com.fecamp19.backend.controllers.classroom;

import java.util.ArrayList;
import java.util.List;

import com.fecamp19.backend.dtos.classroom.ClassroomDTOMapper;
import com.fecamp19.backend.dtos.classroom.response.SubjectClassroomResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Staff;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.classroom.request.CreateClassroomRequestDTO;
import com.fecamp19.backend.dtos.classroom.request.CreateTeacherRequestDTO;
import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.classroom.response.ClassroomResponseDTO;
import com.fecamp19.backend.dtos.classroom.response.TeacherResponseDTO;
import com.fecamp19.backend.services.classroom.ClassroomService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class ClassroomController {
    
    private final ClassroomService classroomService;

    // 2.2 Get classroom by ID
    // GET /api/v1/classrooms/:classId
    @GetMapping("/classrooms/{classId}")
    public ResponseEntity<ApiResponse<ClassroomResponseDTO>> findClassroomById(
        @PathVariable Long classId) {
        
        Classroom classroom = classroomService.findClassroomById(classId);
        return ResponseEntity.ok(new ApiResponse<>("success", ClassroomDTOMapper.toClassroomResponse(classroom)));
    }
    
    // 2.3. Get classrooms by BaanID
    // GET /api/v1/baans/{baanId}/classrooms
    @GetMapping("/baans/{baanId}/classrooms")
    public ResponseEntity<ApiResponse<List<ClassroomResponseDTO>>> getClassroomsByBaan(
        @PathVariable Long baanId,
        @RequestParam(defaultValue = "asc") String sortByOrder
    ) {
        // The service handles finding classrooms associated with this Baan ID
        List<Classroom> classrooms = classroomService.findClassroomByBaanId(baanId, sortByOrder);
        return ResponseEntity.ok(new ApiResponse<>("success", ClassroomDTOMapper.toClassroomResponseList(classrooms)));
    }

    // 2.4 Create classroom for specific Baan
    // POST /api/v1/baans/{baanId}/classrooms
    @PreAuthorize("hasAnyAuthority('CREATE_CLASSROOM', 'FULL_ACCESS')")
    @PostMapping("/baans/{baanId}/classrooms")
    public ResponseEntity<ApiResponse<Object>> createClassroom(
        @PathVariable Long baanId,
        @RequestBody CreateClassroomRequestDTO classroomRequest) {
    
        // This service handles creating classroom for that baanId
        Classroom newClassroom = classroomService.createClassroom(baanId, classroomRequest.subject());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", ClassroomDTOMapper.toClassroomResponse(newClassroom)));
    }

    // 2.5. Add staff to classroom teachers
    // POST /api/v1/classrooms/:classId/staffs
    @PreAuthorize("hasAnyAuthority('ADD_STAFF', 'FULL_ACCESS')")
    @PostMapping("/classrooms/{classId}/staffs")
    public ResponseEntity<ApiResponse<TeacherResponseDTO>> addStaff(
        @PathVariable Long classId,
        @RequestBody CreateTeacherRequestDTO createTeacherRequestDTO
    ) {
        
        Staff staff = classroomService.createTeacher(classId, createTeacherRequestDTO.staffId());
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", ClassroomDTOMapper.toTeacherResponse(staff)));
    }

    // 2.6 Remove staff from classroom teachers
    // DELETE /api/v1/classrooms/:classId/staffs/:staffId
    @PreAuthorize("hasAnyAuthority('REMOVE_STAFF', 'FULL_ACCESS')")
    @DeleteMapping("/classrooms/{classId}/staffs/{staffId}")
    public ResponseEntity<Void> removeStaff(
        @PathVariable Long classId,
        @PathVariable Long staffId
    ) {
        classroomService.deleteTeacher(classId, staffId);
        return ResponseEntity.noContent().build(); // 204 No content
    }

    // 2.7 Delete classroom
    // DELETE /api/v1/classrooms/:classId
    @PreAuthorize("hasAnyAuthority('DELETE_CLASSROOM', 'FULL_ACCESS')")
    @DeleteMapping("/classrooms/{classId}")
    public ResponseEntity<Void> deleteClassroom(
        @PathVariable Long classId
    ) {
        classroomService.deleteClassroom(classId);
        return ResponseEntity.noContent().build(); // 204 No content
    }

    // 2.14 Find Classrooms by Subject
    // GET /api/v1/classrooms/subject
    @GetMapping("/classrooms/subject")
    public ResponseEntity<ApiResponse<List<SubjectClassroomResponseDTO>>> findClassroomsBySubject(
            @RequestParam(required = false) List<SUBJECT> subjects
    ) {
        if (subjects == null) {
            subjects = new ArrayList<>();
        }
        List<SubjectClassroomResponseDTO> result = classroomService.findClassroomsBySubjects(subjects);
        return ResponseEntity.ok(new ApiResponse<>(
                "success",
                result
        ));
    }
}

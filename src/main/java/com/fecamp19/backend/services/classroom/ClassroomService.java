package com.fecamp19.backend.services.classroom;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fecamp19.backend.dtos.response.classroom.ClassroomResponse;
import com.fecamp19.backend.dtos.response.classroom.TeacherResponse;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomStaffRepository;

@Service
public class ClassroomService {
    @Autowired
    private ClassroomRepository classroomRepository;
    @Autowired
    private ClassroomStaffRepository classroomStaffRepository;

    public ClassroomResponse findClassroomById(Long id){ return new ClassroomResponse(); }

    public List<ClassroomResponse> findClassroomByBaanId(Long baanId, String sortDirection){
        return new ArrayList<>();
    }

    public ClassroomResponse createClassroom(Long baanId, SUBJECT subject){
        return new ClassroomResponse();
    }

    public TeacherResponse createTeacher(Long classId, Long staffId){
        return new TeacherResponse();
    }

    public void deleteTeacher(Long classId, Long staffId){
        return;
    }

    public void deleteClassroom(Long classId){
        return;
    }

    // helper func
    private ClassroomResponse mapToClassroomResponse(Classroom classroom) {
        
        List<TeacherResponse> staffList = new ArrayList<>();
    
        if (classroom.getStaffs() != null) {
            staffList = classroom.getStaffs().stream()
                    .map(classroomStaff -> mapToTeacherResponse(classroomStaff.getStaff()))
                    .collect(Collectors.toList());
        }

        return ClassroomResponse.builder()
                .classId(classroom.getId())
                .baanId(classroom.getBaan().getId())
                .subject(classroom.getSubject())
                .staffs(staffList)
                .build();
    }

    private TeacherResponse mapToTeacherResponse(Staff staff) {
        if (staff == null) return null;
        return TeacherResponse.builder()
                .name(staff.getName())
                .engineerDepartment(staff.getEngineerDepartment())
                .build();
    }
}

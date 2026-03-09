package com.fecamp19.backend.services.classroom;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public Classroom findClassroomById(Long id){ return new Classroom(); }

    public List<Classroom> findClassroomByBaanId(Long baanId, String sortDirection){
        return new ArrayList<>();
    }

    public Classroom createClassroom(Long baanId, SUBJECT subject){
        return new Classroom();
    }

    public Staff createTeacher(Long classId, Long staffId){
        return new Staff();
    }

    public void deleteTeacher(Long classId, Long staffId){
        return;
    }

    public void deleteClassroom(Long classId){
        return;
    }
}

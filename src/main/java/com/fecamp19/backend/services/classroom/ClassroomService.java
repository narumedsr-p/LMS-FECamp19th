package com.fecamp19.backend.services.classroom;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.ClassroomStaff;
import com.fecamp19.backend.models.classroom.ClassroomStaffPK;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomStaffRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;

@Service
public class ClassroomService {
    @Autowired
    private ClassroomRepository classroomRepository;
    @Autowired
    private ClassroomStaffRepository classroomStaffRepository;
    @Autowired
    private BaanRepository baanRepository;
    @Autowired
    private StaffRepository staffRepository;

    @Transactional(readOnly = true)
    public Classroom findClassroomById(Long id) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom not found"));

        // Ensure staffs collection is initialized before leaving the transactional context
        if (classroom.getStaffs() != null) {
            classroom.getStaffs().size();
        }

        return classroom;
    }

    @Transactional(readOnly = true)
    public List<Classroom> findClassroomByBaanId(Long baanId, String sortDirection) {
        Sort sort = "desc".equalsIgnoreCase(sortDirection)
                ? Sort.by("subject").descending()
                : Sort.by("subject").ascending();
        List<Classroom> classrooms = classroomRepository.findByBaanId(baanId, sort);

        // Initialize staffs collections for all classrooms
        classrooms.forEach(c -> {
            if (c.getStaffs() != null) {
                c.getStaffs().size();
            }
        });

        return classrooms;
    }

    public Classroom createClassroom(Long baanId, SUBJECT subject) {
        Baan baan = baanRepository.findById(baanId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Baan not found"));
        Classroom classroom = Classroom.builder()
                .baan(baan)
                .subject(subject)
                .build();
        return classroomRepository.save(classroom);
    }

    public Staff createTeacher(Long classId, Long staffId) {
        Classroom classroom = classroomRepository.findById(classId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom not found"));
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found"));
        ClassroomStaffPK pk = new ClassroomStaffPK(classId, staffId);
        if (classroomStaffRepository.existsById(pk)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Staff already assigned");
        }
        ClassroomStaff classroomStaff = ClassroomStaff.builder()
                .id(pk)
                .classroom(classroom)
                .staff(staff)
                .build();
        classroomStaffRepository.save(classroomStaff);
        return staff;
    }

    public void deleteTeacher(Long classId, Long staffId) {
        ClassroomStaffPK pk = new ClassroomStaffPK(classId, staffId);
        if (!classroomStaffRepository.existsById(pk)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Membership not found");
        }
        classroomStaffRepository.deleteById(new ClassroomStaffPK(classId, staffId));
    }

    public void deleteClassroom(Long classId) {
        if (!classroomRepository.existsById(classId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom not found");
        }
        classroomRepository.deleteById(classId);
    }
}

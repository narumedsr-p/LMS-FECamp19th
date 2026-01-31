package com.fecamp19.backend.repositories.classroom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.classroom.ClassroomStaff;
import com.fecamp19.backend.models.classroom.ClassroomStaffPK;

@Repository
public interface ClassroomStaffRepository extends JpaRepository<ClassroomStaff, ClassroomStaffPK> {
    
}

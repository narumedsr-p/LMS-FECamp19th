package com.fecamp19.backend.repositories.classroom;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.classroom.ClassroomStaff;
import com.fecamp19.backend.models.classroom.ClassroomStaffPK;


@Repository
public interface ClassroomStaffRepository extends JpaRepository<ClassroomStaff, ClassroomStaffPK> {
    @Query("SELECT cs FROM ClassroomStaff cs WHERE cs.id.staffId = :userId")
    List<ClassroomStaff> findByUserId(@Param("userId") Long userId);
}

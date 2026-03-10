package com.fecamp19.backend.repositories.interaction;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.Feedback;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    @Query("SELECT f FROM Feedback f WHERE f.classroom.id IN :classroomIds")
    List<Feedback> findAllByClassroomIds(@Param("classroomIds") List<Long> classroomIds);
}

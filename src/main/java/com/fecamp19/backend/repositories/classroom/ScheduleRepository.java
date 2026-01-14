package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.models.classroom.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}

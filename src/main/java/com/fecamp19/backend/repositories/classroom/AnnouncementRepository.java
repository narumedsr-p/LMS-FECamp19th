package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.models.classroom.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
}

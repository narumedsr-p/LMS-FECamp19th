package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.models.classroom.Baan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BaanRepository extends JpaRepository<Baan, Long> {
}

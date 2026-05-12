package com.fecamp19.backend.repositories.examination;

import com.fecamp19.backend.models.examination.CamperAnswer;
import com.fecamp19.backend.models.examination.ExamVenue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamVenueRepository extends JpaRepository<ExamVenue, Long> {
     ExamVenue findByCamperId(Long camperId);
}

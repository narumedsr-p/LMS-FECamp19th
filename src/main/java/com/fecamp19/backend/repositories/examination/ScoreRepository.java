package com.fecamp19.backend.repositories.examination;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.Score;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {
     List<Score> findByCamperId(Long camperId);
     List<Score> findByCamperIdAndTestType(Long camperId, TESTTYPE testType);
     List<Score> findByCamperIdAndSubject(Long camperId, SUBJECT subject);
     List<Score> findByCamperIdAndTestTypeAndSubject(Long camperId, TESTTYPE testType, SUBJECT subject);

     Optional<Score> findFirstByCamper_IdAndTestTypeAndSubjectOrderByGradedAtDesc(
             Long camperId, TESTTYPE testType, SUBJECT subject);
}

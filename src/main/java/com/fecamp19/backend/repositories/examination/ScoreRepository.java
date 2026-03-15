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
     List<Score> findByTestType(TESTTYPE testType);
     List<Score> findByTestTypeAndSubject(TESTTYPE testType, SUBJECT subject);
     Optional<Score> findByCamperIdAndTestTypeandSubject(Long camperId, 
                                                         TESTTYPE testType, 
                                                         SUBJECT subject);
}


package com.fecamp19.backend.repositories.examination;

import java.util.List;

import com.fecamp19.backend.models.examination.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.CamperAnswer;

@Repository
public interface CamperAnswerRepository extends JpaRepository<CamperAnswer, Long> {
     List<CamperAnswer> findByCamperId(Long camperId);
     List<CamperAnswer> findByCamperIdAndTestType(Long camperId, TESTTYPE testType);
     List<CamperAnswer> findByCamperIdAndSubject( Long camperId, SUBJECT subject);
     List<CamperAnswer> findByCamperIdAndTestTypeAndSubject(Long camperId,
                                                            TESTTYPE testType,
                                                            SUBJECT subject);
}

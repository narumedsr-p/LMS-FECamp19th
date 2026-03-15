package com.fecamp19.backend.repositories.examination;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.CamperAnswer;

@Repository
public interface CamperAnswerRepository extends JpaRepository<CamperAnswer, Long> {
     List<CamperAnswer> findByCamperIdAndTestTypeAndSubject(Long camperId, TESTTYPE testType, SUBJECT subject);
}

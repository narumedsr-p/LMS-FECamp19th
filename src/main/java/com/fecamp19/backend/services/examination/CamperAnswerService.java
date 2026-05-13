package com.fecamp19.backend.services.examination;

import com.fecamp19.backend.dtos.examination.response.CamperAnswerListResponseDTO;
import com.fecamp19.backend.dtos.examination.response.CamperAnswerResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.CamperAnswer;
import com.fecamp19.backend.repositories.examination.CamperAnswerRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class CamperAnswerService {

    @Autowired
    private CamperAnswerRepository camperAnswerRepository;
    @Autowired
    private CamperRepository camperRepository;

    public List<CamperAnswerListResponseDTO> getAnswersByCamperId(Long camperId, TESTTYPE testType, SUBJECT subject) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }

        List<CamperAnswer> answers;
        if (testType != null && subject != null) {
            answers = camperAnswerRepository.findByCamperIdAndTestTypeAndSubject(camperId, testType, subject);
        } else if (testType != null) {
            answers = camperAnswerRepository.findByCamperIdAndTestType(camperId, testType);
        } else if (subject != null) {
            answers = camperAnswerRepository.findByCamperIdAndSubject(camperId, subject);
        } else {
            answers = camperAnswerRepository.findByCamperId(camperId);
        }

        Map<TESTTYPE, Map<SUBJECT, List<CamperAnswerResponseDTO>>> grouped = answers.stream()
                .filter(a -> a.getTestType() != null && a.getSubject() != null)
                .collect(Collectors.groupingBy(
                        CamperAnswer::getTestType,
                        Collectors.groupingBy(
                                CamperAnswer::getSubject,
                                Collectors.mapping(CamperAnswerResponseDTO::from, Collectors.toList())
                        )
                ));

        return grouped.entrySet().stream()
                .flatMap(testTypeEntry -> testTypeEntry.getValue().entrySet().stream()
                        .map(subjectEntry -> new CamperAnswerListResponseDTO(
                                testTypeEntry.getKey(),
                                subjectEntry.getKey(),
                                subjectEntry.getValue()
                        ))
                )
                .toList();
    }
}


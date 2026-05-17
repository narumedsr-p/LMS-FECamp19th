package com.fecamp19.backend.services.examination;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.examination.response.ScoreListResponseDTO;
import com.fecamp19.backend.dtos.examination.response.ScoreResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamStatistics;
import com.fecamp19.backend.models.examination.Score;
import com.fecamp19.backend.repositories.examination.ExamStatisticsRepository;
import com.fecamp19.backend.repositories.examination.ScoreRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ScoreService {

    private final ScoreRepository scoreRepository;
    private final CamperRepository camperRepository;
    private final ExamStatisticsRepository examStatisticsRepository;

    public List<ScoreListResponseDTO> getScoresByCamperId(Long camperId, TESTTYPE testType, SUBJECT subject) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }

        List<Score> scores;
        if (testType != null && subject != null) {
            scores = scoreRepository.findByCamperIdAndTestTypeAndSubject(camperId, testType, subject);
        } else if (testType != null) {
            scores = scoreRepository.findByCamperIdAndTestType(camperId, testType);
        } else if (subject != null) {
            scores = scoreRepository.findByCamperIdAndSubject(camperId, subject);
        } else {
            scores = scoreRepository.findByCamperId(camperId);
        }

        // Build (testType, subject) -> fullScore lookup from ExamStatistics
        Map<String, Float> fullScoreMap = examStatisticsRepository.findAll().stream()
                .collect(Collectors.toMap(
                        s -> s.getTestType() + "_" + s.getSubject(),
                        s -> (float) s.getFullScore()
                ));

        Map<TESTTYPE, List<ScoreResponseDTO>> grouped = scores.stream()
                .filter(s -> s.getTestType() != null)
                .collect(Collectors.groupingBy(
                        Score::getTestType,
                        Collectors.mapping(
                                s -> ScoreResponseDTO.from(s,
                                        fullScoreMap.getOrDefault(s.getTestType() + "_" + s.getSubject(), 0f)),
                                Collectors.toList()
                        )
                ));

        return grouped.entrySet().stream()
                .map(entry -> new ScoreListResponseDTO(entry.getKey(), entry.getValue()))
                .toList();
    }
}

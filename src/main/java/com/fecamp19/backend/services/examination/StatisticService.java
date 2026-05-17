package com.fecamp19.backend.services.examination;

import com.fecamp19.backend.dtos.examination.response.CamperStatisticsResponseDTO;
import com.fecamp19.backend.dtos.examination.response.StatisticsResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamStatistics;
import com.fecamp19.backend.models.examination.Score;
import com.fecamp19.backend.repositories.examination.ExamStatisticsRepository;
import com.fecamp19.backend.repositories.examination.ScoreRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class StatisticService {

    private final CamperRepository camperRepository;
    private final ScoreRepository scoreRepository;
    private final ExamStatisticsRepository examStatisticsRepository;

    public CamperStatisticsResponseDTO getStatisticsByCamperId(Long camperId, TESTTYPE testType, SUBJECT subject) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }

        ExamStatistics snapshot = examStatisticsRepository
                .findByTestTypeAndSubject(testType, subject)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Statistics for " + testType + "/" + subject + " not found"));

        var scoreEntry = scoreRepository
                .findFirstByCamper_IdAndTestTypeAndSubjectOrderByGradedAtDesc(camperId, testType, subject);

        double camperScore = scoreEntry.map(s -> (double) s.getScore()).orElse(0.0);
        Double percentile  = scoreEntry.map(Score::getPercentile).orElse(null);

        return new CamperStatisticsResponseDTO(
                testType,
                subject,
                snapshot.getFullScore(),
                new CamperStatisticsResponseDTO.Statistics(
                        camperScore,
                        percentile,
                        snapshot.getMean(),
                        snapshot.getMedian(),
                        snapshot.getSd()
                )
        );
    }

    public StatisticsResponseDTO getStatistics(TESTTYPE testType, SUBJECT subject) {
        ExamStatistics snapshot = examStatisticsRepository
                .findByTestTypeAndSubject(testType, subject)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Statistics for " + testType + "/" + subject + " not found"));

        return new StatisticsResponseDTO(
                testType,
                subject,
                snapshot.getFullScore(),
                new StatisticsResponseDTO.Statistics(
                        snapshot.getMean(),
                        snapshot.getMedian(),
                        snapshot.getSd()
                )
        );
    }

}

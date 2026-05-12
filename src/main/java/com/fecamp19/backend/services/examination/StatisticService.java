package com.fecamp19.backend.services.examination;

import com.fecamp19.backend.dtos.examination.response.CamperStatisticsResponseDTO;
import com.fecamp19.backend.dtos.examination.response.StatisticsResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.repositories.examination.ScoreRepository;
import com.fecamp19.backend.repositories.examination.projections.ScoreStatisticsProjection;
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

    public CamperStatisticsResponseDTO getStatisticsByCamperId(Long camperId, TESTTYPE testType, SUBJECT subject) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }

        ScoreStatisticsProjection aggregate = fetchAggregateStats(testType, subject);
        Double percentile = fetchCamperPercentile(camperId, testType, subject);

        return new CamperStatisticsResponseDTO(
                testType,
                subject,
                new CamperStatisticsResponseDTO.Statistics(
                        aggregate.getMean(),
                        aggregate.getMedian(),
                        aggregate.getMax(),
                        aggregate.getMin(),
                        aggregate.getSd(),
                        percentile,
                        toScoreRange(aggregate.getMin(), aggregate.getMax())
                )
        );
    }

    public StatisticsResponseDTO getStatistics(TESTTYPE testType, SUBJECT subject) {
        ScoreStatisticsProjection aggregate = fetchAggregateStats(testType, subject);

        return new StatisticsResponseDTO(
                testType,
                subject,
                new StatisticsResponseDTO.Statistics(
                        aggregate.getMean(),
                        aggregate.getMedian(),
                        aggregate.getMax(),
                        aggregate.getMin(),
                        aggregate.getSd(),
                        toScoreRange(aggregate.getMin(), aggregate.getMax())
                )
        );
    }

    private ScoreStatisticsProjection fetchAggregateStats(TESTTYPE testType, SUBJECT subject) {
        return scoreRepository.getAggregateStatistics(
                testType == null ? null : testType.name(),
                subject == null ? null : subject.name()
        );
    }

    private Double fetchCamperPercentile(Long camperId, TESTTYPE testType, SUBJECT subject) {
        Double percentile = scoreRepository.getCamperPercentile(
                camperId,
                testType == null ? null : testType.name(),
                subject == null ? null : subject.name()
        );

        return percentile == null ? 0 : percentile;
    }

    private String toScoreRange(Double min, Double max) {
        return String.format("%.2f-%.2f", min, max);
    }
}


package com.fecamp19.backend.services.examination;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fecamp19.backend.dtos.examination.response.ExamStatisticsCamperDto;
import com.fecamp19.backend.dtos.examination.response.ExamStatisticsVckDto;
import com.fecamp19.backend.dtos.examination.response.StatisticsCamperDto;
import com.fecamp19.backend.dtos.examination.response.StatisticsVckDto;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.Score;
import com.fecamp19.backend.repositories.examination.ScoreRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final ScoreRepository scoreRepository;

    public ExamStatisticsCamperDto getStatisticsCamper(Long camperId, TESTTYPE testType, SUBJECT subject) {

        List<Score> scores = scoreRepository.findByTestTypeAndSubject(testType, subject);

        if (scores.isEmpty()) {
            throw new RuntimeException("No scores found");
        }

        List<Float> values = scores.stream()
                .map(Score::getScore)
                .sorted()
                .toList();

        float camperScore = scoreRepository
                .findByCamperIdAndTestTypeAndSubject(camperId, testType, subject)
                .orElseThrow(() -> new RuntimeException("Score not found for camperId: " + camperId))
                .getScore();

        float mean = (float) values.stream()
                .mapToDouble(Float::doubleValue)
                .average()
                .orElse(0);

        float median = calculateMedian(values);
        float max = Collections.max(values);
        float min = Collections.min(values);
        float sd = calculateStdDev(values, mean);
        int percentile = calculatePercentile(values, camperScore);
        String scoreRange = min + "-" + max;

        StatisticsCamperDto statistics = new StatisticsCamperDto(
                mean,
                median,
                max,
                min,
                sd,
                percentile,
                scoreRange
        );

        return new ExamStatisticsCamperDto(testType, subject, statistics);
    }

       public ExamStatisticsVckDto getStatisticsVck(Long camperId, TESTTYPE testType, SUBJECT subject) {

        List<Score> scores = scoreRepository.findByTestType(testType);

        if (scores.isEmpty()) {
            throw new RuntimeException("No scores found");
        }

        List<Float> values = scores.stream()
                .map(Score::getScore)
                .sorted()
                .toList();

        float mean = (float) values.stream()
                .mapToDouble(Float::doubleValue)
                .average()
                .orElse(0);

        float median = calculateMedian(values);
        float max = Collections.max(values);
        float min = Collections.min(values);
        float sd = calculateStdDev(values, mean);
        String scoreRange = min + "-" + max;

        StatisticsVckDto statistics = new StatisticsVckDto(
                mean,
                median,
                max,
                min,
                sd,
                scoreRange
        );

        return new ExamStatisticsVckDto(testType, subject, statistics);
    }

    private float calculateMedian(List<Float> values) {
        int size = values.size();

        if (size % 2 == 0) {
            return (values.get(size / 2 - 1) + values.get(size / 2)) / 2;
        } else {
            return values.get(size / 2);
        }
    }

    private float calculateStdDev(List<Float> values, float mean) {

        double variance = values.stream()
                .mapToDouble(v -> Math.pow(v - mean, 2))
                .average()
                .orElse(0);

        return (float) Math.sqrt(variance);
    }

    private int calculatePercentile(List<Float> values, float camperScore) {

        long atOrBelow = values.stream().filter(v -> v <= camperScore).count();
        return (int) ((atOrBelow * 100.0) / values.size());


    }
}

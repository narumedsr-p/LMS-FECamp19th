package com.fecamp19.backend.services.examination;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.fecamp19.backend.dtos.examination.response.ReviewListResponseDto;
import com.fecamp19.backend.dtos.examination.response.ReviewResponseDto;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.CamperAnswer;
import com.fecamp19.backend.models.examination.ExamSolution;
import com.fecamp19.backend.repositories.examination.CamperAnswerRepository;
import com.fecamp19.backend.repositories.examination.ExamSolutionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CheckAnswerService {

    private final ExamSolutionRepository examSolutionRepository;
    private final CamperAnswerRepository camperAnswerRepository;

    public ReviewListResponseDto checkAnswers(TESTTYPE testType, SUBJECT subject, Long camperId) {

        List<ExamSolution> solutions = examSolutionRepository
                                .findByTestTypeAndSubject(testType, subject);
        List<CamperAnswer> answers = camperAnswerRepository
                                .findByCamperIdAndTestTypeAndSubject(camperId, testType, subject);

        Map<Integer, CamperAnswer> answerMap = answers.stream()
                .collect(Collectors
                .toMap(CamperAnswer::getQuestionNumber, 
                a -> a,
                (existing, duplicate) -> existing
));

        List<ReviewResponseDto> questionDtos = solutions.stream()
                .map(solution -> {

                CamperAnswer camperAnswer =
                            answerMap.get(solution.getQuestionNumber());

                // String userAnswer = camperAnswer != null ? camperAnswer.getAnswers() : "";


                boolean correct = camperAnswer != null &&
                        camperAnswer.getAnswers().equalsIgnoreCase(solution.getSolutions());

                    return new ReviewResponseDto(
                            solution.getQuestionNumber(),
                            solution.getQType(),
                            correct,
                            solution.getSolutions()
                    );
                })
                .toList();

        return new ReviewListResponseDto(
                testType,
                subject,
                questionDtos
        );
    }
}
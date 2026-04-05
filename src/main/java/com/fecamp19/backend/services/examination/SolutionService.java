package com.fecamp19.backend.services.examination;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.examination.request.UploadSolutionRequestDTO;
import com.fecamp19.backend.dtos.examination.response.SolutionListResponseDTO;
import com.fecamp19.backend.dtos.examination.response.SolutionResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamSolution;
import com.fecamp19.backend.repositories.examination.ExamSolutionRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class SolutionService {

    @Autowired
private ExamSolutionRepository examSolutionRepository;
@Autowired
    private CamperRepository camperRepository;

    public List<SolutionListResponseDTO> getSolutions(Long userId, TESTTYPE testType, SUBJECT subject) {
//        if (!camperRepository.existsById(camperId)) {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
//                    "Camper with ID " + camperId + " not found");
//        }

        List<ExamSolution> solutions;
        if (testType != null && subject != null) {
            solutions = examSolutionRepository.findByTestTypeAndSubject(testType, subject);
        } else if (testType != null) {
            solutions = examSolutionRepository.findByTestType(testType);
        } else if (subject != null) {
            solutions = examSolutionRepository.findBySubject(subject);
        } else {
            solutions = examSolutionRepository.findAll(); 
        }

        System.out.println(solutions.size());
        solutions.forEach(e->{
            System.out.println(e.getSolutions());
            System.out.println(e.getTestType());
            System.out.println(e.getSubject());
            System.out.println(e.getExams());
            System.out.println(e.getQType());
            System.out.println(e.getQuestionNumber());
            System.out.println(e.getId());
            System.out.println(e.getCreatedAt());
            System.out.println(e.getUpdatedAt());
        });
        Map<TESTTYPE, Map<SUBJECT, List<SolutionResponseDTO>>> grouped = solutions.stream()
                .collect(Collectors.groupingBy(
                        ExamSolution::getTestType,
                        Collectors.groupingBy(
                                ExamSolution::getSubject,
                                Collectors.mapping(SolutionResponseDTO::from, Collectors.toList()) // Fix 4: correct DTO + lambda
                        )
                ));

        return grouped.entrySet().stream()
                .flatMap(testTypeEntry -> testTypeEntry.getValue().entrySet().stream()
                        .map(subjectEntry -> new SolutionListResponseDTO(
                                testTypeEntry.getKey(),
                                subjectEntry.getKey(),
                                subjectEntry.getValue()
                        ))
                )
                .toList();
    }


@Transactional
public void uploadExam(UploadSolutionRequestDTO request) {
        boolean exists = examSolutionRepository.existsByTestTypeAndSubjectAndQTypeAndQuestionNumber(
        request.testType(),
        request.subject(),
        request.qType(),
        request.questionNumber()
    );

    if (exists) {
        throw new ResponseStatusException(HttpStatus.CONFLICT, "This question already exists");
    }
    ExamSolution examSolution = ExamSolution.builder()
            .testType(request.testType())
            .subject(request.subject())
            .qType(request.qType())
            .questionNumber(request.questionNumber())
            .exams(request.exam())
            .solutions(request.solution())
            .build();

    examSolutionRepository.save(examSolution);
}

}


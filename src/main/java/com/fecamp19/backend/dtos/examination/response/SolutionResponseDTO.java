package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.models.examination.ExamSolution;

public record SolutionResponseDTO(

    QType qType,
    Integer questionNumber,
    String exams,
    String solutions
) {
    public static SolutionResponseDTO from(ExamSolution examSolution) {
        return new SolutionResponseDTO(
                examSolution.getQType(),
                examSolution.getQuestionNumber(),
                examSolution.getExams(),
                examSolution.getSolutions()
        );
    }
}
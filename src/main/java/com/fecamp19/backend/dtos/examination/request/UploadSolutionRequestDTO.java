package com.fecamp19.backend.dtos.examination.request;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamSolution;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UploadSolutionRequestDTO(
        @NotNull
        TESTTYPE testType,
        @NotNull
        SUBJECT subject,
        @NotNull
        QType qType,
        @NotNull
        Integer questionNumber,
        @NotBlank
        String exam,
        @NotBlank
        String solution
) {
        public ExamSolution toEntity() {
        return ExamSolution.builder()
            .testType(testType)
            .subject(subject)
            .qType(qType)
            .questionNumber(questionNumber)
            .exams(exam)
            .solutions(solution)
            .build();
}
}



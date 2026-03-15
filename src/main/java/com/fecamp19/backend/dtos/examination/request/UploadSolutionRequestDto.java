package com.fecamp19.backend.dtos.examination.request;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamSolution;

public record UploadSolutionRequestDto(
        TESTTYPE testType,
        SUBJECT subject,
        QType qType,
        Integer questionNumber,
        String exam,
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



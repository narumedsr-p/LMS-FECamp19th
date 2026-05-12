package com.fecamp19.backend.dtos.examination.response;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.models.examination.CamperAnswer;
import com.fecamp19.backend.models.examination.ExamSolution;

public record CamperAnswerResponseDTO(
    QType qType,
    Integer questionNumber,
    boolean correct,
    String answers
){
    public static CamperAnswerResponseDTO from(CamperAnswer camperAnswer) {
        return new CamperAnswerResponseDTO(
                camperAnswer.getQType(),
                camperAnswer.getQuestionNumber(),
                camperAnswer.isCorrect(),
                camperAnswer.getAnswers()
        );
    }
}
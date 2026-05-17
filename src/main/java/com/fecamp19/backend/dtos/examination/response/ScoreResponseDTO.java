package com.fecamp19.backend.dtos.examination.response;

import java.time.LocalDateTime;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.examination.Score;

public record ScoreResponseDTO(
        SUBJECT subject,
        float score,
        float fullScore,
        LocalDateTime gradedAt
) {
    public static ScoreResponseDTO from(Score score, float fullScore) {
        return new ScoreResponseDTO(
                score.getSubject(),
                score.getScore(),
                fullScore,
                score.getGradedAt()
        );
    }
}

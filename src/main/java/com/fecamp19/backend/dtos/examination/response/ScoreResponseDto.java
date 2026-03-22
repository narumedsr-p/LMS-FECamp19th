package com.fecamp19.backend.dtos.examination.response;

import java.time.LocalDateTime;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.examination.Score;


public record ScoreResponseDto(
        SUBJECT subject,
        float score,
        float fullScore,
        LocalDateTime gradedAt
) {
    public static ScoreResponseDto from(Score score) {
        return new ScoreResponseDto(
                score.getSubject(),
                score.getScore(),
                score.getFullScore(),
                score.getGradedAt()
        );
    }
}
 

  
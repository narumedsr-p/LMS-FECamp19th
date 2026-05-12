package com.fecamp19.backend.repositories.examination.projections;

public interface ScoreStatisticsProjection {
    Double getMean();
    Double getMedian();
    Double getMax();
    Double getMin();
    Double getSd();
}

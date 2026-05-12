package com.fecamp19.backend.repositories.examination;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.Score;
import com.fecamp19.backend.repositories.examination.projections.ScoreStatisticsProjection;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {
     List<Score> findByCamperId(Long camperId);
     List<Score> findByCamperIdAndTestType(Long camperId, TESTTYPE testType);
     List<Score> findByCamperIdAndSubject( Long camperId, SUBJECT subject);
     List<Score> findByCamperIdAndTestTypeAndSubject(Long camperId,
                                                       TESTTYPE testType,
                                                       SUBJECT subject);

     @Query(value = """
             SELECT
                 COALESCE(AVG(pct), 0) AS mean,
                 COALESCE(PERCENTILE_CONT(0.5) WITHIN GROUP (ORDER BY pct), 0) AS median,
                 COALESCE(MAX(pct), 0) AS max,
                 COALESCE(MIN(pct), 0) AS min,
                 COALESCE(STDDEV_SAMP(pct), 0) AS sd
             FROM (
                 SELECT (s.score::double precision / NULLIF(s.full_score, 0)::double precision) * 100 AS pct
                 FROM score s
                 WHERE s.full_score > 0
                   AND (:testType IS NULL OR s.test_type = :testType)
                   AND (:subject IS NULL OR s.subject = :subject)
             ) scoped_scores
             """, nativeQuery = true)
     ScoreStatisticsProjection getAggregateStatistics(@Param("testType") String testType, @Param("subject") String subject);

     @Query(value = """
             WITH filtered AS (
                 SELECT
                     s.camper_id,
                     (s.score::double precision / NULLIF(s.full_score, 0)::double precision) * 100 AS pct
                 FROM score s
                 WHERE s.full_score > 0
                   AND (:testType IS NULL OR s.test_type = :testType)
                   AND (:subject IS NULL OR s.subject = :subject)
             ),
             camper_score AS (
                 SELECT AVG(f.pct) AS avg_pct
                 FROM filtered f
                 WHERE f.camper_id = :camperId
             ),
             camper_distribution AS (
                 SELECT AVG(f.pct) AS avg_pct
                 FROM filtered f
                 GROUP BY f.camper_id
             )
             SELECT COALESCE(
                 (
                     SELECT 100.0 * COUNT(*) / NULLIF((SELECT COUNT(*) FROM camper_distribution), 0)
                     FROM camper_distribution cd
                     WHERE cd.avg_pct <= (SELECT avg_pct FROM camper_score)
                 ),
                 0
             )
             """, nativeQuery = true)
     Double getCamperPercentile(
             @Param("camperId") Long camperId,
             @Param("testType") String testType,
             @Param("subject") String subject
     );
}


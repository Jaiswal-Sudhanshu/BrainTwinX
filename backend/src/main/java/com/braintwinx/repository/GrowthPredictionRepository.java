package com.braintwinx.repository;

import com.braintwinx.entity.GrowthPrediction;
import com.braintwinx.entity.Patient;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Persistence for {@link GrowthPrediction}.
 */
public interface GrowthPredictionRepository extends JpaRepository<GrowthPrediction, Long> {

    Optional<GrowthPrediction> findByPublicId(String publicId);

    /** Historical forecasts without a tracked lesion are ineligible for display. */
    @Query("""
            SELECT g FROM GrowthPrediction g WHERE g.patient = :patient
              AND (g.lesionKey IS NOT NULL OR g.status <> com.braintwinx.entity.GrowthAnalysisStatus.COMPLETED)
            ORDER BY g.createdAt DESC LIMIT 1
            """)
    Optional<GrowthPrediction> findFirstByPatientOrderByCreatedAtDesc(Patient patient);

    @Query("""
            SELECT g FROM GrowthPrediction g WHERE g.patient = :patient
              AND (g.lesionKey IS NOT NULL OR g.status <> com.braintwinx.entity.GrowthAnalysisStatus.COMPLETED)
            ORDER BY g.createdAt DESC
            """)
    Page<GrowthPrediction> findByPatientOrderByCreatedAtDesc(Patient patient, Pageable pageable);

    /** Safety assertion support: see {@link PredictionRepository#countBySyntheticTrue()}. */
    long countBySyntheticTrue();
}

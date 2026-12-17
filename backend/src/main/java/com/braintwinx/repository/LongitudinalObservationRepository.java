package com.braintwinx.repository;

import com.braintwinx.entity.LongitudinalObservation;
import com.braintwinx.entity.Patient;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LongitudinalObservationRepository extends JpaRepository<LongitudinalObservation, Long> {
    List<LongitudinalObservation> findByPatientAndLesionKeyAndReferenceGridKeyOrderByScanDateAsc(
            Patient patient, String lesionKey, String referenceGridKey);
}

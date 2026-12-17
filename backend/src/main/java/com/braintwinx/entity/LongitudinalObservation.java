package com.braintwinx.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "longitudinal_observations")
public class LongitudinalObservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scan_id")
    private Scan scan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "segmentation_result_id")
    private SegmentationResult segmentation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reviewed_by_user_id")
    private User reviewedBy;

    @Column(nullable = false)
    private Instant reviewedAt;

    @Column(nullable = false, length = 64)
    private String lesionKey;

    @Column(nullable = false, length = 64)
    private String referenceGridKey;

    @Column(nullable = false, length = 64)
    private String studyKey;

    @Column(nullable = false)
    private LocalDate scanDate;

    @Column(nullable = false, precision = 12, scale = 6)
    private BigDecimal rowSpacingMm;

    @Column(nullable = false, precision = 12, scale = 6)
    private BigDecimal columnSpacingMm;

    protected LongitudinalObservation() {}

    public LongitudinalObservation(SegmentationResult segmentation, User reviewer, String lesionKey,
                                   String referenceGridKey, String studyKey, BigDecimal rowSpacingMm,
                                   BigDecimal columnSpacingMm) {
        this.segmentation = segmentation;
        this.scan = segmentation.getScan();
        this.patient = scan.getPatient();
        this.reviewedBy = reviewer;
        this.reviewedAt = Instant.now();
        this.lesionKey = lesionKey;
        this.referenceGridKey = referenceGridKey;
        this.studyKey = studyKey;
        this.scanDate = scan.getScanDate();
        this.rowSpacingMm = rowSpacingMm;
        this.columnSpacingMm = columnSpacingMm;
    }

    public static boolean supports(SegmentationResult segmentation) {
        Long area = segmentation.getTumorAreaPx();
        return !segmentation.isSynthetic() && segmentation.isTumorDetected()
                && area != null && area > 0 && area <= 224L * 224
                && Integer.valueOf(224).equals(segmentation.getMaskWidth())
                && Integer.valueOf(224).equals(segmentation.getMaskHeight())
                && segmentation.getModelVersion() != null
                && segmentation.getPreprocessingVersion() != null
                && segmentation.getScan().getScanType() != ScanType.OTHER;
    }

    public boolean isComparableTo(LongitudinalObservation reference) {
        return supports(segmentation)
                && scan.getScanType() == reference.scan.getScanType()
                && Objects.equals(segmentation.getModelVersion().getId(), reference.segmentation.getModelVersion().getId())
                && segmentation.getPreprocessingVersion().equals(reference.segmentation.getPreprocessingVersion())
                && rowSpacingMm.compareTo(reference.rowSpacingMm) == 0
                && columnSpacingMm.compareTo(reference.columnSpacingMm) == 0;
    }

    public Scan getScan() { return scan; }
    public SegmentationResult getSegmentation() { return segmentation; }
    public LocalDate getScanDate() { return scanDate; }
    public String getStudyKey() { return studyKey; }
}
